package com.credx.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.InputStream;
import java.io.IOException;

@Configuration
public class FirebaseConfig {

    @PostConstruct
    public void init() {
        try {
            GoogleCredentials credentials;
            String firebaseEnv = System.getenv("FIREBASE_CREDENTIALS");

            if (firebaseEnv != null && !firebaseEnv.trim().isEmpty()) {
                // Load from environment variable (Render)
                credentials = GoogleCredentials.fromStream(new java.io.ByteArrayInputStream(firebaseEnv.getBytes()));
                System.out.println("Firebase credentials loaded from environment variable.");
            } else {
                // Fallback to local file (Development)
                InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("firebase-service-account.json");
                if (serviceAccount == null) {
                    System.err.println("Warning: firebase-service-account.json not found in classpath. Firebase initialization skipped.");
                    return;
                }
                credentials = GoogleCredentials.fromStream(serviceAccount);
                System.out.println("Firebase credentials loaded from classpath file.");
            }

            FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(credentials)
                .build();
                
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                System.out.println("Firebase successfully initialized.");
            }
        } catch (IOException e) {
            System.err.println("Error initializing Firebase: " + e.getMessage());
        }
    }
    
    @Bean
    public Firestore firestore() {
        // Returns the Firestore instance after FirebaseApp has been initialized.
        return FirestoreClient.getFirestore();
    }
}
