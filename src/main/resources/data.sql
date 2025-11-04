-- === USERS ===
INSERT INTO USERS (id, name, email, role) VALUES
                                               (1, 'Alice Smith', 'alice@example.com', 'STUDENT'),
                                               (2, 'Bob Johnson', 'bob@example.com', 'TEACHER'),
                                               (3, 'Charlie Brown', 'charlie@example.com', 'STUDENT') ON CONFLICT DO NOTHING;

-- === PROFILES ===
INSERT INTO profiles (id, user_id, bio, avatar_url) VALUES
                                                       (1, 1, 'I love programming', 'https://example.com/avatar1.png'),
                                                       (2, 2, 'Java teacher', 'https://example.com/avatar2.png'),
                                                       (3, 3, 'Enthusiastic learner', 'https://example.com/avatar3.png') ON CONFLICT DO NOTHING;

-- === CATEGORIES ===
INSERT INTO categories (id, name) VALUES
                                    (1, 'Programming'),
                                    (2, 'Design') ON CONFLICT DO NOTHING;

-- === COURSES ===
INSERT INTO courses (id, title, description, category_id, teacher_id, duration, start_date) VALUES
                                                                                               (1, 'Java Basics', 'Learn Java from scratch', 1, 2, '4 weeks', '2025-11-10'),
                                                                                               (2, 'UI/UX Design', 'Design beautiful apps', 2, 2, '3 weeks', '2025-11-15')  ON CONFLICT DO NOTHING;

-- === ENROLLMENTS ===
INSERT INTO enrollments (id, user_id, course_id, enroll_date, status) VALUES
                                                                         (1, 1, 1, CURRENT_DATE, 'ENROLLED'),
                                                                         (2, 3, 2, CURRENT_DATE, 'ENROLLED')  ON CONFLICT DO NOTHING;

-- === MODULES ===
INSERT INTO modules (id, course_id, title, order_index, description) VALUES
                                                                        (1, 1, 'Introduction to Java', 1, 'Basics of Java'),
                                                                        (2, 1, 'OOP in Java', 2, 'Object-oriented programming concepts'),
                                                                        (3, 2, 'Design Principles', 1, 'UI/UX fundamentals')  ON CONFLICT DO NOTHING;

-- === LESSONS ===
INSERT INTO lessons (id, module_id, title, content, video_url) VALUES
                                                                  (1, 1, 'Java Syntax', 'Variables, types, operators', 'https://example.com/video1'),
                                                                  (2, 2, 'Classes and Objects', 'OOP concepts', 'https://example.com/video2')  ON CONFLICT DO NOTHING;

-- === ASSIGNMENTS ===
INSERT INTO assignments (id, lesson_id, title, description, due_date, max_score) VALUES
    (1, 1, 'Variables Exercise', 'Practice variables', '2025-11-20', 10)  ON CONFLICT DO NOTHING;

-- === QUIZZES ===
INSERT INTO quizzes (id, module_id, title, time_limit) VALUES
    (1, 1, 'Java Basics Quiz', 30)  ON CONFLICT DO NOTHING;
