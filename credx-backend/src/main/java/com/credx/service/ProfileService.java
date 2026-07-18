package com.credx.service;

import com.credx.model.StudentProfile;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutionException;

@Service
public class ProfileService {

    private final Firestore firestore;
    private static final String COLLECTION_NAME = "students";

    public ProfileService(Firestore firestore) {
        this.firestore = firestore;
    }

    /**
     * Saves or updates a student profile in Firestore.
     * @param profile The student profile to save
     * @return The update time as a string
     */
    public String saveProfile(StudentProfile profile) throws ExecutionException, InterruptedException {
        ApiFuture<WriteResult> collectionsApiFuture = firestore.collection(COLLECTION_NAME).document(profile.getUid()).set(profile);
        return collectionsApiFuture.get().getUpdateTime().toString();
    }

    /**
     * Retrieves a student profile from Firestore by UID.
     * @param uid The unique identifier of the student
     * @return The StudentProfile if found, null otherwise
     */
    public StudentProfile getProfile(String uid) throws ExecutionException, InterruptedException {
        DocumentReference documentReference = firestore.collection(COLLECTION_NAME).document(uid);
        ApiFuture<DocumentSnapshot> future = documentReference.get();
        DocumentSnapshot document = future.get();

        if (document.exists()) {
            return document.toObject(StudentProfile.class);
        }
        return null;
    }
}
