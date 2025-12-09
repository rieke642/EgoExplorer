DROP TABLE IF EXISTS Test CASCADE;
DROP TABLE IF EXISTS Question CASCADE;
DROP TABLE IF EXISTS Answer CASCADE;
DROP TABLE IF EXISTS PersonalityType CASCADE;
DROP TABLE IF EXISTS answer_points CASCADE;
DROP TABLE IF EXISTS "User" CASCADE;
DROP TABLE IF EXISTS TestResult CASCADE;
DROP TABLE IF EXISTS personality_points CASCADE;



CREATE TABLE Test (
                      id SERIAL PRIMARY KEY,
                      title VARCHAR(255) NOT NULL,
                      timeStamp BIGINT
);

CREATE TABLE Question (
                          id SERIAL PRIMARY KEY,
                          test_id INTEGER NOT NULL,
                          text VARCHAR(255) NOT NULL,
                          FOREIGN KEY (test_id) REFERENCES Test(id) ON DELETE SET NULL
);

CREATE TABLE Answer (
                        id SERIAL PRIMARY KEY,
                        text VARCHAR(255) NOT NULL,
                        question_id INT,
                        FOREIGN KEY (question_id) REFERENCES Question(id) ON DELETE CASCADE
);


CREATE TABLE PersonalityType (
                                 id SERIAL PRIMARY KEY,
                                 type_name VARCHAR(255) NOT NULL,
                                 description TEXT
);

CREATE TABLE answer_points (
                               answer_id INT NOT NULL,
                               personality_type_id INT NOT NULL,
                               points INT NOT NULL,
                               PRIMARY KEY (answer_id, personality_type_id),
                               FOREIGN KEY (answer_id) REFERENCES Answer(id) ON DELETE CASCADE,
                               FOREIGN KEY (personality_type_id) REFERENCES PersonalityType(id) ON DELETE CASCADE
);

CREATE TABLE "User" (
                        id SERIAL PRIMARY KEY,
                        username VARCHAR(255) NOT NULL,
                        password VARCHAR(255) NOT NULL,
                        salt VARCHAR(255) NOT NULL
);

CREATE TABLE TestResult (
                              id SERIAL PRIMARY KEY,
                              test_id INT,
                              user_id INT,
                              FOREIGN KEY (test_id) REFERENCES Test(id) ON DELETE CASCADE,
                              FOREIGN KEY (user_id) REFERENCES "User"(id) ON DELETE CASCADE
);

CREATE TABLE personality_points (
                                      test_result_id INT NOT NULL,
                                      personality_type_id INT NOT NULL,
                                      points INT NOT NULL,
                                      FOREIGN KEY (test_result_id) REFERENCES TestResult(id) ON DELETE CASCADE,
                                      FOREIGN KEY (personality_type_id) REFERENCES PersonalityType(id) ON DELETE CASCADE
);


