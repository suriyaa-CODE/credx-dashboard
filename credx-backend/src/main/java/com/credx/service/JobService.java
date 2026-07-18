package com.credx.service;

import com.credx.model.JobPosting;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.time.LocalDate;

@Service
public class JobService {

    private final Firestore firestore;
    private static final String COLLECTION_NAME = "jobs";

    public JobService(Firestore firestore) {
        this.firestore = firestore;
    }

    /**
     * Retrieves all job postings.
     * @return List of JobPosting
     */
    public List<JobPosting> getAllJobs() throws ExecutionException, InterruptedException {
        ApiFuture<QuerySnapshot> future = firestore.collection(COLLECTION_NAME).get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        List<JobPosting> jobs = new ArrayList<>();
        for (DocumentSnapshot document : documents) {
            jobs.add(document.toObject(JobPosting.class));
        }
        return jobs;
    }

    /**
     * Retrieves a single job posting by ID.
     * @param id The job ID
     * @return JobPosting if found, null otherwise
     */
    public JobPosting getJobById(String id) throws ExecutionException, InterruptedException {
        DocumentReference documentReference = firestore.collection(COLLECTION_NAME).document(id);
        ApiFuture<DocumentSnapshot> future = documentReference.get();
        DocumentSnapshot document = future.get();
        if (document.exists()) {
            return document.toObject(JobPosting.class);
        }
        return null;
    }

    /**
     * Creates a new job posting.
     * @param job The JobPosting object
     * @return The created JobPosting with generated ID
     */
    public JobPosting createJob(JobPosting job) throws ExecutionException, InterruptedException {
        if (job.getId() == null || job.getId().isEmpty()) {
            job.setId(UUID.randomUUID().toString());
        }
        if (job.getPostedDate() == null) {
            job.setPostedDate(LocalDate.now().toString());
        }
        firestore.collection(COLLECTION_NAME).document(job.getId()).set(job).get();
        return job;
    }

    /**
     * Seeds realistic sample job postings into the database.
     * @return List of created sample jobs
     */
    public List<JobPosting> seedJobs() throws ExecutionException, InterruptedException {
        List<JobPosting> sampleJobs = Arrays.asList(
            new JobPosting(UUID.randomUUID().toString(), "Software Engineer", "TechCorp", "Build scalable systems.", Arrays.asList("Java", "Spring Boot", "AWS"), "Bangalore", "HYBRID", 7.5, true, "₹12,00,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "Data Analyst", "DataGenix", "Analyze large datasets.", Arrays.asList("Python", "SQL", "Tableau"), "Hyderabad", "ONSITE", 8.0, false, "₹9,00,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "Frontend Developer", "WebWorks", "Create beautiful UIs.", Arrays.asList("JavaScript", "React", "CSS"), "Remote", "REMOTE", 7.0, false, "₹10,00,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "ML Engineer", "AI Solutions", "Train and deploy models.", Arrays.asList("Python", "TensorFlow", "PyTorch"), "Pune", "ONSITE", 8.5, true, "₹15,00,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "DevOps Engineer", "CloudNet", "Manage infrastructure.", Arrays.asList("Linux", "Docker", "Kubernetes", "AWS"), "Chennai", "HYBRID", 7.5, true, "₹13,00,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "Product Manager", "Innovate LLC", "Lead product vision.", Arrays.asList("Agile", "Jira", "Communication"), "Bangalore", "HYBRID", 7.5, false, "₹14,00,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "UX Designer", "CreativeInc", "Design user experiences.", Arrays.asList("Figma", "UI/UX", "Wireframing"), "Remote", "REMOTE", 7.5, false, "₹9,50,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "Backend Developer", "ServerSys", "Develop robust APIs.", Arrays.asList("Node.js", "Express", "MongoDB"), "Hyderabad", "ONSITE", 7.5, true, "₹11,50,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "Full Stack Developer", "StartupX", "End to end web development.", Arrays.asList("React", "Node.js", "PostgreSQL"), "Chennai", "HYBRID", 8.0, false, "₹11,00,000", LocalDate.now().toString()),
            new JobPosting(UUID.randomUUID().toString(), "Cloud Architect", "Enterprise Cloud", "Design cloud architectures.", Arrays.asList("AWS", "Azure", "System Design"), "Pune", "REMOTE", 8.5, true, "₹18,00,000", LocalDate.now().toString())
        );

        for (JobPosting job : sampleJobs) {
            firestore.collection(COLLECTION_NAME).document(job.getId()).set(job).get();
        }

        return sampleJobs;
    }
}
