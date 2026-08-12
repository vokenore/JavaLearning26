package com.vokennore;

import com.vokennore.controller.CourseController;
import com.vokennore.controller.HomeworkController;
import com.vokennore.controller.LessonController;
import com.vokennore.controller.SubscriptionController;
import com.vokennore.controller.TaskController;
import com.vokennore.controller.UserController;
import com.vokennore.controller.UserProfileController;
import com.vokennore.dto.CourseDto;
import com.vokennore.dto.HomeworkDto;
import com.vokennore.dto.LessonDto;
import com.vokennore.dto.SubscriptionDto;
import com.vokennore.dto.TaskDto;
import com.vokennore.dto.UserCreateDto;
import com.vokennore.dto.UserDto;
import com.vokennore.dto.UserProfileDto;
import com.vokennore.entity.Difficulty;
import com.vokennore.entity.Role;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
@ComponentScan(basePackageClasses = Application.class)
public class Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(Application.class);

        UserController userController = context.getBean(UserController.class);
        UserProfileController userProfileController = context.getBean(UserProfileController.class);
        CourseController courseController = context.getBean(CourseController.class);
        LessonController lessonController = context.getBean(LessonController.class);
        TaskController taskController = context.getBean(TaskController.class);
        HomeworkController homeworkController = context.getBean(HomeworkController.class);
        SubscriptionController subscriptionController = context.getBean(SubscriptionController.class);

        System.out.println("=~- USER");
        System.out.println(userController.create(new UserCreateDto("alice@example.com", "pass123", Role.STUDENT)));
        System.out.println(userController.create(new UserCreateDto("bob@example.com", "pass456", Role.MENTOR)));
        System.out.println(userController.create(new UserCreateDto("temp@example.com", "temp123", Role.STUDENT)));
        System.out.println(userController.getById(1L));
        userController.delete(3L);
        System.out.println(userController.update(1L, new UserDto(1L, "alice.updated@example.com", Role.STUDENT)));
        System.out.println(userController.getById(1L));

        System.out.println("=~- USER PROFILE");
        System.out.println(userProfileController.create(new UserProfileDto(null, 1L, "avatar1.png", "111-111", "Alice", "Smith")));
        System.out.println(userProfileController.create(new UserProfileDto(null, 2L, "avatar2.png", "222-222", "Bob", "Jones")));
        System.out.println(userProfileController.getById(1L));
        userProfileController.delete(2L);
        System.out.println(userProfileController.update(1L, new UserProfileDto(null, 1L, "avatar1-new.png", "111-999", "Alice", "Smith-Updated")));
        System.out.println(userProfileController.getById(1L));

        System.out.println("=~- COURSE");
        System.out.println(courseController.create(new CourseDto(null, "Java Basics", Difficulty.EASY, "Intro to Java")));
        System.out.println(courseController.create(new CourseDto(null, "Spring Core", Difficulty.MEDIUM, "Intro to Spring")));
        System.out.println(courseController.create(new CourseDto(null, "Temp Course", Difficulty.HARD, "To be deleted")));
        System.out.println(courseController.getById(1L));
        courseController.delete(3L);
        System.out.println(courseController.update(1L, new CourseDto(1L, "Java Basics Updated", Difficulty.EASY, "Updated description")));
        System.out.println(courseController.getById(1L));

        System.out.println("=~- LESSON");
        System.out.println(lessonController.create(new LessonDto(null, 1L, "Variables", 1, "Lesson about variables")));
        System.out.println(lessonController.create(new LessonDto(null, 1L, "Loops", 2, "Lesson about loops")));
        System.out.println(lessonController.create(new LessonDto(null, 1L, "Temp Lesson", 3, "To be deleted")));
        System.out.println(lessonController.getById(1L));
        lessonController.delete(3L);
        System.out.println(lessonController.update(1L, new LessonDto(1L, 1L, "Variables Updated", 1, "Updated lesson content")));
        System.out.println(lessonController.getById(1L));

        System.out.println("=~- TASK");
        System.out.println(taskController.create(new TaskDto(null, 1L, "What is a variable?", "A named storage location")));
        System.out.println(taskController.create(new TaskDto(null, 1L, "What is a loop?", "A repeated block of code")));
        System.out.println(taskController.getById(1L));
        taskController.delete(2L);
        System.out.println(taskController.update(1L, new TaskDto(1L, 1L, "What is a variable? Updated", "Updated right answer")));
        System.out.println(taskController.getById(1L));

        System.out.println("=~- HOMEWORK");
        System.out.println(homeworkController.create(new HomeworkDto(null, 1L, "Write a program using variables", "Sample solution")));
        System.out.println(homeworkController.create(new HomeworkDto(null, 2L, "Write a program using loops", "Sample solution 2")));
        System.out.println(homeworkController.getById(1L));
        homeworkController.delete(2L);
        System.out.println(homeworkController.update(1L, new HomeworkDto(null, 1L, "Write a program using variables (updated)", "Updated sample solution")));
        System.out.println(homeworkController.getById(1L));

        System.out.println("=~- SUBSCRIPTION");
        System.out.println(subscriptionController.create(new SubscriptionDto(1L, 1L, 1L, LocalDate.now(), false, 2L)));
        System.out.println(subscriptionController.create(new SubscriptionDto(1L, 2L, 1L, LocalDate.now(), false, 2L)));
        System.out.println(subscriptionController.getById(1L, 1L));
        subscriptionController.delete(1L, 2L);
        System.out.println(subscriptionController.update(1L, 1L, new SubscriptionDto(1L, 1L, 1L, LocalDate.now(), true, 2L)));
        System.out.println(subscriptionController.getById(1L, 1L));

        System.out.println(subscriptionController.enrollAndSetCurrentLesson(
                new SubscriptionDto(1L, 1L, null, LocalDate.now(), false, 2L), 1L));

        context.close();
    }
}
