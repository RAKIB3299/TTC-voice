-- Oracle Database Setup Script (K-Group)
-- NOTE: Change password 'orcl' before use in production

-- Connect as system user
CONN system/orcl

-- User setup (bbs-user)
DROP USER bbs_user CASCADE;
CREATE USER bbs_user IDENTIFIED BY orcl
    DEFAULT TABLESPACE users
    TEMPORARY TABLESPACE temp;
GRANT DBA TO bbs_user;

CONN bbs_user/orcl

-- Drop existing objects
DROP TABLE comments PURGE;
DROP TABLE threads PURGE;

-- Create tables
CREATE TABLE threads (
    th_id          NUMBER(10)
        GENERATED ALWAYS AS IDENTITY
        CONSTRAINT pk_threads PRIMARY KEY,
    th_title       VARCHAR2(100 CHAR) NOT NULL,
    th_description VARCHAR2(500 CHAR),
    th_uname       VARCHAR2(30 CHAR),
    th_date        DATE DEFAULT SYSDATE NOT NULL
);

CREATE TABLE comments (
    cm_id     NUMBER(10)
        GENERATED ALWAYS AS IDENTITY
        CONSTRAINT pk_comments PRIMARY KEY,
    th_id     NUMBER(10) NOT NULL
        CONSTRAINT fk_comments_th_id
            REFERENCES threads(th_id)
            ON DELETE CASCADE,
    cm_uname  VARCHAR2(30 CHAR),
    cm_talk   VARCHAR2(500 CHAR) NOT NULL,
    cm_date   DATE DEFAULT SYSDATE
);

CREATE INDEX idx_comments_th_id ON comments(th_id);

EXIT