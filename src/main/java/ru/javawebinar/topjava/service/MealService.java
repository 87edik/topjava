package ru.javawebinar.topjava.service;

import org.springframework.stereotype.Service;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.model.User;
import ru.javawebinar.topjava.repository.MealRepository;
import ru.javawebinar.topjava.repository.UserRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static ru.javawebinar.topjava.util.ValidationUtil.checkNotFound;

@Service
public class MealService {

    private final MealRepository repository;

    public MealService(MealRepository repository) {
        this.repository = repository;
    }

    public Meal create(Meal meal, int userId) {
        return repository.save(meal, userId);
    }

    public void delete(int id, int userId) {
        checkNotFound(repository.delete(id, userId), id);
    }

    public Meal get(int id, int userId) {
        return checkNotFound(repository.get(id, userId), id);
    }

    public List<Meal> getAll(int userId) {
        return repository.getAll(userId);
    }

    public List<Meal> getBetweenInclusive(LocalDate startDate, LocalDate endDate, int userId) {
        LocalDateTime startDateTime;
        if (startDate == null) {
            startDateTime = LocalDateTime.of(1, 1, 1, 0, 0);
        } else {
            startDateTime = startDate.atStartOfDay();
        }
        LocalDateTime endDateTime;
        if (endDate == null) {
            endDateTime = LocalDateTime.of(3000, 1, 1, 0, 0);
        } else {
            endDateTime = endDate.plusDays(1).atStartOfDay();
        }
        return repository.getBetweenHalfOpen(startDateTime, endDateTime, userId);
    }

    public void update(Meal meal, int userId) {
        checkNotFound(repository.save(meal, userId), meal.getId());
    }
}