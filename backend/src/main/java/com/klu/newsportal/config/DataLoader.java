package com.klu.newsportal.config;

import com.klu.newsportal.entity.Article;
import com.klu.newsportal.entity.PortalUser;
import com.klu.newsportal.repository.ArticleRepository;
import com.klu.newsportal.repository.PortalUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(PortalUserRepository portalUserRepository, ArticleRepository articleRepository) {
        return args -> {
            if (portalUserRepository.count() == 0) {
                portalUserRepository.saveAll(List.of(
                        new PortalUser(1L, "Asha Reddy", "asha@gmail.com", "9876543210"),
                        new PortalUser(2L, "Ravi Kumar", "ravi@gmail.com", "9123456780"),
                        new PortalUser(3L, "Meena Das", "meena@gmail.com", "9000011111")
                ));
            }

            if (articleRepository.count() == 0) {
                articleRepository.saveAll(List.of(
                        new Article(101L, "Campus Tech Fest", "Students showcased AI projects.", "Campus", 1L),
                        new Article(102L, "Library Upgrade", "Digital library access launched.", "Education", 2L),
                        new Article(103L, "Sports Meet", "Annual sports event starts next week.", "Sports", 3L)
                ));
            }
        };
    }
}
