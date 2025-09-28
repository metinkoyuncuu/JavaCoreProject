package com.example.CoreProject.Core.Configuration;

import com.example.CoreProject.Core.Repositories.BaseRepository;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.example.CoreProject",
        repositoryBaseClass = BaseRepository.class
)
public class RepositoryConfiguration {
}