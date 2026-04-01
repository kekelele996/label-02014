package com.depression.config;

import com.depression.entity.User;
import com.depression.entity.Questionnaire;
import com.depression.repository.UserRepository;
import com.depression.repository.QuestionnaireRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final QuestionnaireRepository questionnaireRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        initAdmin();
        initTestUser();
        initQuestionnaire();
    }

    private void initAdmin() {
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRealName("系统管理员");
            admin.setRole(1);
            admin.setStatus(1);
            userRepository.save(admin);
            log.info("初始化管理员账号: admin/admin123");
        }
    }

    private void initTestUser() {
        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRealName("测试用户");
            user.setRole(0);
            user.setStatus(1);
            userRepository.save(user);
            log.info("初始化测试用户: user/user123");
        }
    }

    private void initQuestionnaire() {
        if (questionnaireRepository.count() == 0) {
            Questionnaire q = new Questionnaire();
            q.setTitle("PHQ-9抑郁症筛查量表");
            q.setDescription("PHQ-9是一个简便、有效的抑郁症筛查工具，共9个问题，请根据过去两周的情况作答。");
            q.setQuestions("[" +
                "{\"id\":1,\"text\":\"做事时提不起劲或没有兴趣\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":2,\"text\":\"感到心情低落、沮丧或绝望\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":3,\"text\":\"入睡困难、睡不安稳或睡眠过多\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":4,\"text\":\"感觉疲倦或没有活力\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":5,\"text\":\"食欲不振或吃太多\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":6,\"text\":\"觉得自己很糟或觉得自己很失败\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":7,\"text\":\"对事物专注有困难\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":8,\"text\":\"动作或说话速度变慢或烦躁不安\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}," +
                "{\"id\":9,\"text\":\"有不如死掉或用某种方式伤害自己的念头\",\"options\":[{\"value\":0,\"text\":\"完全不会\"},{\"value\":1,\"text\":\"好几天\"},{\"value\":2,\"text\":\"一半以上的天数\"},{\"value\":3,\"text\":\"几乎每天\"}]}" +
            "]");
            q.setStatus(1);
            questionnaireRepository.save(q);
            log.info("初始化PHQ-9问卷");
        }
    }
}
