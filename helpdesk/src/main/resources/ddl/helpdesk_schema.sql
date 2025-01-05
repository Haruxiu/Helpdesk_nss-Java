--
-- PostgreSQL database dump
--

-- Dumped from database version 17.0 (Debian 17.0-1.pgdg120+1)
-- Dumped by pg_dump version 17.0 (Debian 17.0-1.pgdg120+1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: helpdesk; Type: SCHEMA; Schema: -; Owner: helpdesk
--

CREATE SCHEMA helpdesk;


ALTER SCHEMA helpdesk OWNER TO helpdesk;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: comment; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.comment (
    id bigint NOT NULL,
    text text NOT NULL,
    customer_id bigint NOT NULL,
    issue_id bigint NOT NULL
);


ALTER TABLE helpdesk.comment OWNER TO helpdesk;

--
-- Name: customer; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.customer (
    id bigint NOT NULL
);


ALTER TABLE helpdesk.customer OWNER TO helpdesk;

--
-- Name: customer_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.customer_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.customer_id_seq OWNER TO helpdesk;

--
-- Name: customer_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.customer_id_seq OWNED BY helpdesk.customer.id;


--
-- Name: department; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.department (
    description text NOT NULL,
    name character varying(50) NOT NULL,
    id bigint NOT NULL
);


ALTER TABLE helpdesk.department OWNER TO helpdesk;

--
-- Name: department_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.department_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.department_id_seq OWNER TO helpdesk;

--
-- Name: department_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.department_id_seq OWNED BY helpdesk.department.id;


--
-- Name: department_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.department_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.department_seq OWNER TO helpdesk;

--
-- Name: employee; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.employee (
    role character varying(50) NOT NULL,
    year_of_experience integer,
    id bigint NOT NULL,
    department_id bigint
);


ALTER TABLE helpdesk.employee OWNER TO helpdesk;

--
-- Name: employee_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.employee_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.employee_id_seq OWNER TO helpdesk;

--
-- Name: employee_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.employee_id_seq OWNED BY helpdesk.employee.id;


--
-- Name: issue; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.issue (
    created_at timestamp with time zone NOT NULL,
    deadline timestamp with time zone,
    description text NOT NULL,
    name character varying(50) NOT NULL,
    priority integer,
    id bigint NOT NULL,
    current_status_id bigint,
    customer_id bigint NOT NULL,
    issue_type_id bigint
);


ALTER TABLE helpdesk.issue OWNER TO helpdesk;

--
-- Name: issue_assignment; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.issue_assignment (
    assign_at timestamp with time zone NOT NULL,
    id bigint NOT NULL,
    issue_id bigint NOT NULL,
    assign_by_manager bigint NOT NULL,
    assign_to_employee bigint NOT NULL
);


ALTER TABLE helpdesk.issue_assignment OWNER TO helpdesk;

--
-- Name: issue_assignment_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_assignment_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_assignment_id_seq OWNER TO helpdesk;

--
-- Name: issue_assignment_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.issue_assignment_id_seq OWNED BY helpdesk.issue_assignment.id;


--
-- Name: issue_assignment_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_assignment_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_assignment_seq OWNER TO helpdesk;

--
-- Name: issue_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_id_seq OWNER TO helpdesk;

--
-- Name: issue_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.issue_id_seq OWNED BY helpdesk.issue.id;


--
-- Name: issue_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_seq OWNER TO helpdesk;

--
-- Name: issue_type; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.issue_type (
    id bigint NOT NULL
);


ALTER TABLE helpdesk.issue_type OWNER TO helpdesk;

--
-- Name: issue_type_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_type_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_type_id_seq OWNER TO helpdesk;

--
-- Name: issue_type_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.issue_type_id_seq OWNED BY helpdesk.issue_type.id;


--
-- Name: issue_type_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_type_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_type_seq OWNER TO helpdesk;

--
-- Name: issue_update; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.issue_update (
    description text,
    id bigint NOT NULL,
    name character varying(50) NOT NULL,
    status_id bigint NOT NULL,
    time_spent integer,
    update_at timestamp with time zone NOT NULL,
    issue_assignment_id bigint NOT NULL
);


ALTER TABLE helpdesk.issue_update OWNER TO helpdesk;

--
-- Name: issue_update_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_update_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_update_id_seq OWNER TO helpdesk;

--
-- Name: issue_update_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.issue_update_id_seq OWNED BY helpdesk.issue_update.id;


--
-- Name: issue_update_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.issue_update_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.issue_update_seq OWNER TO helpdesk;

--
-- Name: reaction; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.reaction (
    emoji character varying(50) NOT NULL,
    customer_id bigint NOT NULL,
    id bigint NOT NULL,
    issue_id bigint NOT NULL
);


ALTER TABLE helpdesk.reaction OWNER TO helpdesk;

--
-- Name: response; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.response (
    created_at timestamp with time zone NOT NULL,
    is_positive boolean NOT NULL,
    id bigint NOT NULL,
    response_type character varying(31) NOT NULL
);


ALTER TABLE helpdesk.response OWNER TO helpdesk;

--
-- Name: response_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.response_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.response_id_seq OWNER TO helpdesk;

--
-- Name: response_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.response_id_seq OWNED BY helpdesk.response.id;


--
-- Name: response_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.response_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.response_seq OWNER TO helpdesk;

--
-- Name: status; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk.status (
    color character varying(50) NOT NULL,
    name character varying(100) NOT NULL,
    progress integer NOT NULL,
    id bigint NOT NULL,
    issue_type_id bigint
);


ALTER TABLE helpdesk.status OWNER TO helpdesk;

--
-- Name: status_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.status_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.status_id_seq OWNER TO helpdesk;

--
-- Name: status_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.status_id_seq OWNED BY helpdesk.status.id;


--
-- Name: status_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.status_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.status_seq OWNER TO helpdesk;

--
-- Name: user; Type: TABLE; Schema: helpdesk; Owner: helpdesk
--

CREATE TABLE helpdesk."user" (
    address character varying(200) NOT NULL,
    email character varying(200) NOT NULL,
    first_name character varying(100) NOT NULL,
    last_name character varying(100) NOT NULL,
    phone_number character varying(50) NOT NULL,
    id bigint NOT NULL,
    user_type character varying(31) NOT NULL,
    password character varying(200) NOT NULL,
    username character varying(100) NOT NULL
);


ALTER TABLE helpdesk."user" OWNER TO helpdesk;

--
-- Name: user_id_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.user_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.user_id_seq OWNER TO helpdesk;

--
-- Name: user_id_seq; Type: SEQUENCE OWNED BY; Schema: helpdesk; Owner: helpdesk
--

ALTER SEQUENCE helpdesk.user_id_seq OWNED BY helpdesk."user".id;


--
-- Name: user_seq; Type: SEQUENCE; Schema: helpdesk; Owner: helpdesk
--

CREATE SEQUENCE helpdesk.user_seq
    START WITH 1
    INCREMENT BY 50
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE helpdesk.user_seq OWNER TO helpdesk;

--
-- Name: customer id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.customer ALTER COLUMN id SET DEFAULT nextval('helpdesk.customer_id_seq'::regclass);


--
-- Name: department id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.department ALTER COLUMN id SET DEFAULT nextval('helpdesk.department_id_seq'::regclass);


--
-- Name: employee id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.employee ALTER COLUMN id SET DEFAULT nextval('helpdesk.employee_id_seq'::regclass);


--
-- Name: issue id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue ALTER COLUMN id SET DEFAULT nextval('helpdesk.issue_id_seq'::regclass);


--
-- Name: issue_assignment id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_assignment ALTER COLUMN id SET DEFAULT nextval('helpdesk.issue_assignment_id_seq'::regclass);


--
-- Name: issue_type id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_type ALTER COLUMN id SET DEFAULT nextval('helpdesk.issue_type_id_seq'::regclass);


--
-- Name: issue_update id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_update ALTER COLUMN id SET DEFAULT nextval('helpdesk.issue_update_id_seq'::regclass);


--
-- Name: response id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.response ALTER COLUMN id SET DEFAULT nextval('helpdesk.response_id_seq'::regclass);


--
-- Name: status id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.status ALTER COLUMN id SET DEFAULT nextval('helpdesk.status_id_seq'::regclass);


--
-- Name: user id; Type: DEFAULT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk."user" ALTER COLUMN id SET DEFAULT nextval('helpdesk.user_id_seq'::regclass);


--
-- Name: comment PK_Comment; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.comment
    ADD CONSTRAINT "PK_Comment" PRIMARY KEY (id);


--
-- Name: customer PK_Customer; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.customer
    ADD CONSTRAINT "PK_Customer" PRIMARY KEY (id);


--
-- Name: department PK_Department; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.department
    ADD CONSTRAINT "PK_Department" PRIMARY KEY (id);


--
-- Name: employee PK_Employee; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.employee
    ADD CONSTRAINT "PK_Employee" PRIMARY KEY (id);


--
-- Name: issue PK_Issue; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue
    ADD CONSTRAINT "PK_Issue" PRIMARY KEY (id);


--
-- Name: issue_assignment PK_Issue_assignment; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_assignment
    ADD CONSTRAINT "PK_Issue_assignment" PRIMARY KEY (id);


--
-- Name: issue_update PK_Issue_update; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_update
    ADD CONSTRAINT "PK_Issue_update" PRIMARY KEY (id);


--
-- Name: reaction PK_React; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.reaction
    ADD CONSTRAINT "PK_React" PRIMARY KEY (id);


--
-- Name: response PK_Response; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.response
    ADD CONSTRAINT "PK_Response" PRIMARY KEY (id);


--
-- Name: status PK_Status; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.status
    ADD CONSTRAINT "PK_Status" PRIMARY KEY (id);


--
-- Name: issue_type PK_Status_collection; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_type
    ADD CONSTRAINT "PK_Status_collection" PRIMARY KEY (id);


--
-- Name: user PK_User; Type: CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk."user"
    ADD CONSTRAINT "PK_User" PRIMARY KEY (id);


--
-- Name: comment FK_Comment_Customer; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.comment
    ADD CONSTRAINT "FK_Comment_Customer" FOREIGN KEY (customer_id) REFERENCES helpdesk.customer(id);


--
-- Name: comment FK_Comment_Issue; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.comment
    ADD CONSTRAINT "FK_Comment_Issue" FOREIGN KEY (issue_id) REFERENCES helpdesk.issue(id);


--
-- Name: comment FK_Comment_Response; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.comment
    ADD CONSTRAINT "FK_Comment_Response" FOREIGN KEY (id) REFERENCES helpdesk.response(id);


--
-- Name: employee FK_Employee_work in; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.employee
    ADD CONSTRAINT "FK_Employee_work in" FOREIGN KEY (department_id) REFERENCES helpdesk.department(id);


--
-- Name: issue FK_Issue_Customer; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue
    ADD CONSTRAINT "FK_Issue_Customer" FOREIGN KEY (customer_id) REFERENCES helpdesk.customer(id);


--
-- Name: issue FK_Issue_Status; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue
    ADD CONSTRAINT "FK_Issue_Status" FOREIGN KEY (current_status_id) REFERENCES helpdesk.status(id);


--
-- Name: issue_assignment FK_Issue_assignment_assign_by; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_assignment
    ADD CONSTRAINT "FK_Issue_assignment_assign_by" FOREIGN KEY (assign_by_manager) REFERENCES helpdesk.employee(id);


--
-- Name: issue_assignment FK_Issue_assignment_assign_to; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_assignment
    ADD CONSTRAINT "FK_Issue_assignment_assign_to" FOREIGN KEY (assign_to_employee) REFERENCES helpdesk.employee(id);


--
-- Name: issue_update FK_Issue_update_Issue_assignment; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_update
    ADD CONSTRAINT "FK_Issue_update_Issue_assignment" FOREIGN KEY (issue_assignment_id) REFERENCES helpdesk.issue_assignment(id);


--
-- Name: issue_update FK_Issue_update_Status; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_update
    ADD CONSTRAINT "FK_Issue_update_Status" FOREIGN KEY (status_id) REFERENCES helpdesk.status(id);


--
-- Name: reaction FK_Reaction_Customer; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.reaction
    ADD CONSTRAINT "FK_Reaction_Customer" FOREIGN KEY (customer_id) REFERENCES helpdesk.customer(id);


--
-- Name: reaction FK_Reaction_Issue; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.reaction
    ADD CONSTRAINT "FK_Reaction_Issue" FOREIGN KEY (issue_id) REFERENCES helpdesk.issue(id);


--
-- Name: reaction FK_Reaction_Response; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.reaction
    ADD CONSTRAINT "FK_Reaction_Response" FOREIGN KEY (id) REFERENCES helpdesk.response(id);


--
-- Name: issue_assignment FK_issue_assignment_has; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue_assignment
    ADD CONSTRAINT "FK_issue_assignment_has" FOREIGN KEY (issue_id) REFERENCES helpdesk.issue(id);


--
-- Name: issue FK_issue_issue_type; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.issue
    ADD CONSTRAINT "FK_issue_issue_type" FOREIGN KEY (issue_type_id) REFERENCES helpdesk.issue_type(id);


--
-- Name: status FK_status_issue_type; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.status
    ADD CONSTRAINT "FK_status_issue_type" FOREIGN KEY (issue_type_id) REFERENCES helpdesk.issue_type(id);


--
-- Name: employee fk1dj34jkkvomsn6s6nij7iq79; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.employee
    ADD CONSTRAINT fk1dj34jkkvomsn6s6nij7iq79 FOREIGN KEY (id) REFERENCES helpdesk."user"(id);


--
-- Name: customer fk5jwn6nlida3wkivpmq33aq5li; Type: FK CONSTRAINT; Schema: helpdesk; Owner: helpdesk
--

ALTER TABLE ONLY helpdesk.customer
    ADD CONSTRAINT fk5jwn6nlida3wkivpmq33aq5li FOREIGN KEY (id) REFERENCES helpdesk."user"(id);


--
-- PostgreSQL database dump complete
--

