package com.example.micro_1.handler;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;
import io.camunda.client.api.worker.JobHandler;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ProductHandler implements JobHandler {

    @Override
    @JobWorker(type = "create-product-1")
    public void handle(JobClient client, ActivatedJob job) {
        // Extract variables from the job
        final Map<String, Object> variables = job.getVariablesAsMap();

        // Perform your business logic here
        System.out.printf("Processing job: %s for process instance: %s%n", job.getKey(), job.getProcessInstanceKey());
        System.out.printf("Job variables: %s%n", variables);

        client.newCompleteCommand(job.getKey()).variables(Map.of("createdProduct1", true)).send();

        System.out.println("Job completed successfully: " + job.getKey());
    }
}