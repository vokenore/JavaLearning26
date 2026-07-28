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
import com.vokennore.dto.UserDto;
import com.vokennore.dto.UserProfileDto;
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

        System.out.println("===~~- USER");
        System.out.println(userController.create(new UserDto(null, "alice@example.com", "pass123", "STUDENT")));
        System.out.println(userController.create(new UserDto(null, "bob@example.com", "pass456", "MENTOR")));
        System.out.println(userController.getById(1));
        System.out.println(userController.delete(2));
        System.out.println(userController.update(1, new UserDto(1, "alice.updated@example.com", "newpass", "STUDENT")));
        System.out.println(userController.getById(1));

        System.out.println("===~~- USER PROFILE");
        System.out.println(userProfileController.create(new UserProfileDto(1, "avatar1.png", "111-111", "alice@example.com", "Alice", "Smith")));
        System.out.println(userProfileController.create(new UserProfileDto(2, "avatar2.png", "222-222", "bob@example.com", "Bob", "Jones")));
        System.out.println(userProfileController.getById(1));
        System.out.println(userProfileController.delete(2));
        System.out.println(userProfileController.update(1, new UserProfileDto(1, "avatar1-new.png", "111-999", "alice@example.com", "Alice", "Smith-Updated")));
        System.out.println(userProfileController.getById(1));

        System.out.println("===~~- COURSE");
        System.out.println(courseController.create(new CourseDto(null, "Java Basics", "EASY", "Intro to Java")));
        System.out.println(courseController.create(new CourseDto(null, "Spring Core", "MEDIUM", "Intro to Spring")));
        System.out.println(courseController.getById(1));
        System.out.println(courseController.delete(2));
        System.out.println(courseController.update(1, new CourseDto(1, "Java Basics Updated", "EASY", "Updated description")));
        System.out.println(courseController.getById(1));

        System.out.println("===~~- LESSON");
        System.out.println(lessonController.create(new LessonDto(null, 1, "Variables", 1, "Lesson about variables")));
        System.out.println(lessonController.create(new LessonDto(null, 1, "Loops", 2, "Lesson about loops")));
        System.out.println(lessonController.getById(1));
        System.out.println(lessonController.delete(2));
        System.out.println(lessonController.update(1, new LessonDto(1, 1, "Variables Updated", 1, "Updated lesson content")));
        System.out.println(lessonController.getById(1));

        System.out.println("===~~- TASK");
        System.out.println(taskController.create(new TaskDto(null, 1, "What is a variable?", "A named storage location")));
        System.out.println(taskController.create(new TaskDto(null, 1, "What is a loop?", "A repeated block of code")));
        System.out.println(taskController.getById(1));
        System.out.println(taskController.delete(2));
        System.out.println(taskController.update(1, new TaskDto(1, 1, "What is a variable? Updated", "Updated right answer")));
        System.out.println(taskController.getById(1));

        System.out.println("===~~- HOMEWORK");
        System.out.println(homeworkController.create(new HomeworkDto(1, "Write a program using variables", "Sample solution")));
        System.out.println(homeworkController.create(new HomeworkDto(2, "Write a program using loops", "Sample solution 2")));
        System.out.println(homeworkController.getById(1));
        System.out.println(homeworkController.delete(2));
        System.out.println(homeworkController.update(1, new HomeworkDto(1, "Write a program using variables (updated)", "Updated sample solution")));
        System.out.println(homeworkController.getById(1));

        System.out.println("===~~- SUBSCRIPTION");
        System.out.println(subscriptionController.create(new SubscriptionDto(1, 1, 1, LocalDate.now(), false, 2)));
        System.out.println(subscriptionController.create(new SubscriptionDto(1, 2, 1, LocalDate.now(), false, 2)));
        System.out.println(subscriptionController.getById(1, 1));
        System.out.println(subscriptionController.delete(1, 2));
        System.out.println(subscriptionController.update(1, 1, new SubscriptionDto(1, 1, 1, LocalDate.now(), true, 2)));
        System.out.println(subscriptionController.getById(1, 1));

        context.close();
    }
}