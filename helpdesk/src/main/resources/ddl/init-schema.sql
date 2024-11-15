CREATE SEQUENCE IF NOT EXISTS comment_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS customer_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS department_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS employee_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS issue_assignment_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS issue_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS issue_type_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS issue_update_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS reaction_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS response_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS status_seq START WITH 1 INCREMENT BY 50;

CREATE SEQUENCE IF NOT EXISTS user_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE comment
(
    id          BIGINT NOT NULL,
    text        TEXT   NOT NULL,
    customer_id BIGINT NOT NULL,
    issue_id    BIGINT NOT NULL,
    CONSTRAINT pk_comment PRIMARY KEY (id)
);

CREATE TABLE customer
(
    id BIGINT NOT NULL,
    CONSTRAINT pk_customer PRIMARY KEY (id)
);

CREATE TABLE department
(
    id          BIGINT      NOT NULL,
    description TEXT        NOT NULL,
    name        VARCHAR(50) NOT NULL,
    CONSTRAINT pk_department PRIMARY KEY (id)
);

CREATE TABLE employee
(
    id                 BIGINT   NOT NULL,
    role               SMALLINT NOT NULL,
    year_of_experience INTEGER,
    department_id      BIGINT   NOT NULL,
    CONSTRAINT pk_employee PRIMARY KEY (id)
);

CREATE TABLE issue
(
    id                BIGINT      NOT NULL,
    created_at        TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    deadline          TIMESTAMP WITHOUT TIME ZONE,
    description       TEXT        NOT NULL,
    name              VARCHAR(50) NOT NULL,
    priority          INTEGER,
    current_status_id BIGINT,
    customer_id       BIGINT      NOT NULL,
    issue_type_id     BIGINT,
    CONSTRAINT pk_issue PRIMARY KEY (id)
);

CREATE TABLE issue_assignment
(
    id                 BIGINT NOT NULL,
    assign_at          TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    issue_id           BIGINT NOT NULL,
    assign_by_manager  BIGINT NOT NULL,
    assign_to_employee BIGINT NOT NULL,
    CONSTRAINT pk_issue_assignment PRIMARY KEY (id)
);

CREATE TABLE issue_type
(
    id        BIGINT NOT NULL,
    issue_id  BIGINT NOT NULL,
    status_id BIGINT NOT NULL,
    CONSTRAINT pk_issue_type PRIMARY KEY (id)
);

CREATE TABLE issue_update
(
    id                  BIGINT      NOT NULL,
    description         TEXT,
    name                VARCHAR(50) NOT NULL,
    status_id           BIGINT      NOT NULL,
    time_spent          INTEGER,
    update_at           TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    issue_assignment_id BIGINT      NOT NULL,
    CONSTRAINT pk_issue_update PRIMARY KEY (id)
);

CREATE TABLE reaction
(
    id          BIGINT      NOT NULL,
    emoji       VARCHAR(50) NOT NULL,
    customer_id BIGINT      NOT NULL,
    issue_id    BIGINT      NOT NULL,
    CONSTRAINT pk_reaction PRIMARY KEY (id)
);

CREATE TABLE response
(
    id            BIGINT  NOT NULL,
    response_type VARCHAR(31),
    created_at    TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    is_positive   BOOLEAN NOT NULL,
    CONSTRAINT pk_response PRIMARY KEY (id)
);

CREATE TABLE status
(
    id            BIGINT       NOT NULL,
    color         VARCHAR(50)  NOT NULL,
    name          VARCHAR(100) NOT NULL,
    progress      INTEGER      NOT NULL,
    issue_type_id BIGINT,
    CONSTRAINT pk_status PRIMARY KEY (id)
);

CREATE TABLE "user"
(
    id           BIGINT       NOT NULL,
    user_type    INTEGER,
    address      VARCHAR(200) NOT NULL,
    email        VARCHAR(200) NOT NULL,
    first_name   VARCHAR(100) NOT NULL,
    last_name    VARCHAR(100) NOT NULL,
    phone_number VARCHAR(50)  NOT NULL,
    username     VARCHAR(100) NOT NULL,
    password     VARCHAR(200) NOT NULL,
    CONSTRAINT pk_user PRIMARY KEY (id)
);

ALTER TABLE comment
    ADD CONSTRAINT FK_COMMENT_ON_CUSTOMER FOREIGN KEY (customer_id) REFERENCES customer (id);

ALTER TABLE comment
    ADD CONSTRAINT FK_COMMENT_ON_ID FOREIGN KEY (id) REFERENCES response (id);

ALTER TABLE comment
    ADD CONSTRAINT FK_COMMENT_ON_ISSUE FOREIGN KEY (issue_id) REFERENCES issue (id);

ALTER TABLE customer
    ADD CONSTRAINT FK_CUSTOMER_ON_ID FOREIGN KEY (id) REFERENCES "user" (id);

ALTER TABLE employee
    ADD CONSTRAINT FK_EMPLOYEE_ON_DEPARTMENT FOREIGN KEY (department_id) REFERENCES department (id);

ALTER TABLE employee
    ADD CONSTRAINT FK_EMPLOYEE_ON_ID FOREIGN KEY (id) REFERENCES "user" (id);

ALTER TABLE issue_assignment
    ADD CONSTRAINT FK_ISSUE_ASSIGNMENT_ON_ASSIGN_BY_MANAGER FOREIGN KEY (assign_by_manager) REFERENCES employee (id);

ALTER TABLE issue_assignment
    ADD CONSTRAINT FK_ISSUE_ASSIGNMENT_ON_ASSIGN_TO_EMPLOYEE FOREIGN KEY (assign_to_employee) REFERENCES employee (id);

ALTER TABLE issue_assignment
    ADD CONSTRAINT FK_ISSUE_ASSIGNMENT_ON_ISSUE FOREIGN KEY (issue_id) REFERENCES issue (id);

ALTER TABLE issue
    ADD CONSTRAINT FK_ISSUE_ON_CURRENT_STATUS FOREIGN KEY (current_status_id) REFERENCES status (id);

ALTER TABLE issue
    ADD CONSTRAINT FK_ISSUE_ON_CUSTOMER FOREIGN KEY (customer_id) REFERENCES customer (id);

ALTER TABLE issue
    ADD CONSTRAINT FK_ISSUE_ON_ISSUE_TYPE FOREIGN KEY (issue_type_id) REFERENCES issue_type (id);

ALTER TABLE issue_type
    ADD CONSTRAINT FK_ISSUE_TYPE_ON_ISSUE FOREIGN KEY (issue_id) REFERENCES issue (id);

ALTER TABLE issue_type
    ADD CONSTRAINT FK_ISSUE_TYPE_ON_STATUS FOREIGN KEY (status_id) REFERENCES status (id);

ALTER TABLE issue_update
    ADD CONSTRAINT FK_ISSUE_UPDATE_ON_ISSUE_ASSIGNMENT FOREIGN KEY (issue_assignment_id) REFERENCES issue_assignment (id);

ALTER TABLE issue_update
    ADD CONSTRAINT FK_ISSUE_UPDATE_ON_STATUS FOREIGN KEY (status_id) REFERENCES status (id);

ALTER TABLE reaction
    ADD CONSTRAINT FK_REACTION_ON_CUSTOMER FOREIGN KEY (customer_id) REFERENCES customer (id);

ALTER TABLE reaction
    ADD CONSTRAINT FK_REACTION_ON_ID FOREIGN KEY (id) REFERENCES response (id);

ALTER TABLE reaction
    ADD CONSTRAINT FK_REACTION_ON_ISSUE FOREIGN KEY (issue_id) REFERENCES issue (id);

ALTER TABLE status
    ADD CONSTRAINT FK_STATUS_ON_ISSUE_TYPE FOREIGN KEY (issue_type_id) REFERENCES issue_type (id);