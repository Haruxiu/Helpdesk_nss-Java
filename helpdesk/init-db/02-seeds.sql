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
-- Disable foreign key checks for truncating tables
SET session_replication_role = replica;

-- Truncate all tables (order matters: child tables first)
TRUNCATE TABLE helpdesk.issue_assignment, helpdesk.issue_update, helpdesk.response, helpdesk.reaction, helpdesk.comment, helpdesk.employee, helpdesk.department, helpdesk.issue, helpdesk.status, helpdesk.customer, helpdesk."user", helpdesk.issue_type CASCADE;

-- Enable foreign key checks again
SET session_replication_role = origin;


--
-- Data for Name: user; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk."user" VALUES ('Address 2003787317', 'Username1916315833@cvut.cz', 'FirstName1319867537', 'LastName1538754840', '106774884', 202, 'customer', '$2a$10$dCtBmZ6tYfvpNQEnDk7CVu9zz8rWnruaWUL265utbFk5V9PJ8ZKIK', 'customer');
INSERT INTO helpdesk."user" VALUES ('Address 1647566082', 'Username128100747@cvut.cz', 'FirstName-281773043', 'LastName-1734408191', '845790988', 203, 'employee', '$2a$10$Eb.6wcCDwjM1xCbehmm71eL5Q9o/l.TVV4PqTE1G4Np04J/zGjHGi', 'employee');
INSERT INTO helpdesk."user" VALUES ('Address -153825529', 'Username557081800@cvut.cz', 'FirstName1111461972', 'LastName-111936737', '145140738', 402, 'employee', '$2a$10$5xwmZaeZQCUpW7pIgLY8peLxtlPHQOXdgmRNvept8a5bQ7NO43mSe', 'manager');

--
-- Data for Name: customer; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.customer VALUES (202);


--
-- Data for Name: issue_type; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.issue_type VALUES (2);


--
-- Data for Name: status; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.status VALUES ('red', 'start', 1, 102, 2);
INSERT INTO helpdesk.status VALUES ('green', 'end', 100, 103, 2);
INSERT INTO helpdesk.status VALUES ('green', 'in progress', 50, 104, 2);
INSERT INTO helpdesk.status VALUES ('green', 'in progress', 25, 105, 2);
INSERT INTO helpdesk.status VALUES ('green', 'in progress', 75, 106, 2);


--
-- Data for Name: issue; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.issue VALUES ('2024-12-27 20:05:05.915531+00', '2025-12-12 12:12:12+00', 'Update description', 'Update name1', 1, 2, 103, 202, 2);
INSERT INTO helpdesk.issue VALUES ('2024-12-26 20:05:05.915531+00', '2025-12-11 12:12:12+00', 'Update description', 'Update name2', 10, 3, 103, 202, 2);
INSERT INTO helpdesk.issue VALUES ('2024-12-25 20:05:05.915531+00', '2025-12-10 12:12:12+00', 'Update description', 'Update name3', 3, 4, 103, 202, 2);
INSERT INTO helpdesk.issue VALUES ('2024-12-24 20:05:05.915531+00', '2025-12-9 12:12:12+00', 'Update description', 'Update name4', 4, 5, 103, 202, 2);
INSERT INTO helpdesk.issue VALUES ('2024-12-23 20:05:05.915531+00', '2025-12-8 12:12:12+00', 'Update description', 'Update name5', 5, 6, 103, 202, 2);
INSERT INTO helpdesk.issue VALUES ('2024-12-22 20:05:05.915531+00', '2025-12-7 12:12:12+00', 'Update description', 'Update name6', 7, 7, 103, 202, 2);
INSERT INTO helpdesk.issue VALUES ('2024-12-21 20:05:05.915531+00', '2025-12-6 12:12:12+00', 'Update description', 'Update name7', 5, 8, 103, 202, 2);


--
-- Data for Name: response; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--



--
-- Data for Name: comment; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--



--
-- Data for Name: department; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.department VALUES ('Description-283234656', 'Department-427093631', 2);


--
-- Data for Name: employee; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.employee VALUES ('NORMAL_EMPLOYEE', NULL, 203, 2);
INSERT INTO helpdesk.employee VALUES ('MANAGER', NULL, 402, NULL);


--
-- Data for Name: issue_assignment; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.issue_assignment VALUES ('2025-01-04 16:49:46.268638+00', 1, 2, 402, 203);
INSERT INTO helpdesk.issue_assignment VALUES ('2025-01-04 16:49:46.268638+00', 2, 3, 402, 203);
INSERT INTO helpdesk.issue_assignment VALUES ('2025-01-04 16:49:46.268638+00', 3, 4, 402, 203);
INSERT INTO helpdesk.issue_assignment VALUES ('2025-01-04 16:49:46.268638+00', 4, 5, 402, 203);
INSERT INTO helpdesk.issue_assignment VALUES ('2025-01-04 16:49:46.268638+00', 5, 6, 402, 203);
INSERT INTO helpdesk.issue_assignment VALUES ('2025-01-04 16:49:46.268638+00', 6, 7, 402, 203);
INSERT INTO helpdesk.issue_assignment VALUES ('2025-01-04 16:49:46.268638+00', 7, 8, 402, 203);


--
-- Data for Name: issue_update; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--

INSERT INTO helpdesk.issue_update VALUES ('description 2', 1, 'Update 2', 104, 5, '2025-01-04 18:33:11.963442+00', 1);
INSERT INTO helpdesk.issue_update VALUES ('description end', 2, 'Update to end', 103, 5, '2025-01-04 18:36:31.819207+00', 1);


--
-- Data for Name: reaction; Type: TABLE DATA; Schema: helpdesk; Owner: helpdesk
--



--
-- Name: customer_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.customer_id_seq', 1, false);


--
-- Name: department_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.department_id_seq', 1, false);


--
-- Name: department_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.department_seq', 51, true);


--
-- Name: employee_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.employee_id_seq', 1, false);


--
-- Name: issue_assignment_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_assignment_id_seq', 1, false);


--
-- Name: issue_assignment_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_assignment_seq', 1, true);


--
-- Name: issue_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_id_seq', 1, false);


--
-- Name: issue_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_seq', 51, true);


--
-- Name: issue_type_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_type_id_seq', 1, false);


--
-- Name: issue_type_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_type_seq', 51, true);


--
-- Name: issue_update_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_update_id_seq', 1, false);


--
-- Name: issue_update_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.issue_update_seq', 51, true);


--
-- Name: response_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.response_id_seq', 1, false);


--
-- Name: response_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.response_seq', 1, false);


--
-- Name: status_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.status_id_seq', 1, false);


--
-- Name: status_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.status_seq', 151, true);


--
-- Name: user_id_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.user_id_seq', 1, false);


--
-- Name: user_seq; Type: SEQUENCE SET; Schema: helpdesk; Owner: helpdesk
--

SELECT pg_catalog.setval('helpdesk.user_seq', 451, true);


--
-- PostgreSQL database dump complete
--

