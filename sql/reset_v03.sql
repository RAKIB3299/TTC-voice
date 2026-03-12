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
    th_uid         VARCHAR2(50) NOT NULL,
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
    cm_uid    VARCHAR2(50) NOT NULL,
    cm_uname  VARCHAR2(30 CHAR),
    cm_talk   VARCHAR2(500 CHAR) NOT NULL,
    cm_date   DATE DEFAULT SYSDATE
);

CREATE INDEX idx_comments_th_id ON comments(th_id);

-- Sample data
INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('初めての掲示板です！', 'Bootstrapで掲示板を作ってみました。UIが整っていて便利ですね。', '14b21f95-9074-4fd8-ac8c-8c489aeb1d48', 'Yuki', TO_DATE('2025-11-11 11:11:11', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('きのこたけのこ', 'きのこの山とたけのこの里、どっちが好きですか？', '11111111-2222-3333-4444-555555555555', 'Taro', TO_DATE('2026-02-06 13:45:30', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('雑談スレッド', 'なんでも気軽に話しましょう。', 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'Hanako', TO_DATE('2024-01-02 13:47:53', 'YYYY-MM-DD HH24:MI:SS'));
    
INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, '11111111-2222-3333-4444-555555555555', 'Taro', 'とても見やすいUIですね。',TO_DATE('2025-11-11 11:40:34', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'Hanako', 'CSS書かなくていいの？',TO_DATE('2025-11-11 12:08', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'みゆ', '使いやすい～',TO_DATE('2025-11-11 12:23', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, '11111111-2222-3333-4444-555555555555', '佐藤', 'かっこいい！',TO_DATE('2025-11-11 12:25', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, '11111111-2222-3333-4444-555555555555', 'tsubasa', 'Bootstrap初めて知りました。使い方を教えてほしいです。',TO_DATE('2025-11-11 12:44', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (2, '14b21f95-9074-4fd8-ac8c-8c489aeb1d48', 'Yuki', 'きのこでしょ',TO_DATE('2026-02-06 13:50', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (2, '11111111-2222-3333-4444-555555555555', 'Taro', 'たけのこでしょ',TO_DATE('2026-02-06 13:53', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (2, 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'Hanako', 'きのこの山に一票！',TO_DATE('2026-02-06 13:57', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (2, '11111111-2222-3333-4444-555555555555', 'Taro', 'たけのこの里に一票！',TO_DATE('2026-02-06 14:01', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (2, 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'さくら', 'どっちも好き！',TO_DATE('2026-02-06 14:05', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (2, '11111111-2222-3333-4444-555555555555', 'ichiro', 'きのこかなぁ',TO_DATE('2026-02-06 14:07', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (2, '11111111-2222-3333-4444-555555555555', 'jiro', 'きのこかも',TO_DATE('2026-02-06 14:10', 'YYYY-MM-DD HH24:MI:SS'));

COMMIT;
EXIT