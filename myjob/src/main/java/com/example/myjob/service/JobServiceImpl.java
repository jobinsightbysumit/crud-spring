package com.example.myjob.service;

import com.example.myjob.entity.Job;
import com.example.myjob.exception.ResourceNotFoundException;
import com.example.myjob.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found with id " + id));
    }

    @Override
    public Job updateJob(Long id, Job job) {
        Job existing = getJobById(id);

        existing.setCompanyName(job.getCompanyName());
        existing.setJobRole(job.getJobRole());
        existing.setLocation(job.getLocation());
        existing.setStatus(job.getStatus());
        existing.setAppliedDate(job.getAppliedDate());

        return jobRepository.save(existing);
    }

    @Override
    public void deleteJob(Long id) {
        Job job = getJobById(id);
        jobRepository.delete(job);
    }
}
