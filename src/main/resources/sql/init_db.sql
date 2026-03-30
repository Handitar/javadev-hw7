CREATE TABLE IF NOT EXISTS worker (
                                      ID SERIAL PRIMARY KEY,
                                      NAME VARCHAR(1000) NOT NULL CHECK (LENGTH(NAME) >= 2),
    BIRTHDAY DATE NOT NULL CHECK (EXTRACT(YEAR FROM BIRTHDAY) > 1900),
    LEVEL VARCHAR(10) NOT NULL CHECK (LEVEL IN ('Trainee', 'Junior', 'Middle', 'Senior')),
    SALARY INT NOT NULL CHECK (SALARY BETWEEN 100 AND 100000)
    );

CREATE TABLE IF NOT EXISTS client (
                                      ID SERIAL PRIMARY KEY,
                                      NAME VARCHAR(1000) NOT NULL CHECK (LENGTH(NAME) >= 2)
    );

CREATE TABLE IF NOT EXISTS project (
                                       ID SERIAL PRIMARY KEY,
                                       CLIENT_ID INT NOT NULL REFERENCES client(ID) ON DELETE CASCADE,
    START_DATE DATE NOT NULL,
    FINISH_DATE DATE NOT NULL CHECK (FINISH_DATE > START_DATE)
    );

CREATE TABLE IF NOT EXISTS project_worker (
                                              PROJECT_ID INT NOT NULL REFERENCES project(ID) ON DELETE CASCADE,
    WORKER_ID INT NOT NULL REFERENCES worker(ID) ON DELETE CASCADE,
    PRIMARY KEY (PROJECT_ID, WORKER_ID)
    );