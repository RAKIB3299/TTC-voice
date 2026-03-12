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
    VALUES ('初めての掲示板です！', 'Bootstrapで掲示板を作ってみました。UIが整っていて便利ですね。', '14b21f95-9074-4fd8-ac8c-8c489aeb1d48', 'Yuki', TO_DATE('2023-08-05 00:10', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('きのこたけのこ', 'きのこの山とたけのこの里、どっちが好きですか？', '11111111-2222-3333-4444-555555555555', 'Taro', TO_DATE('2026-02-06 13:45:30', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('雑談スレッド', 'なんでも気軽に話しましょう。', 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'Hanako', TO_DATE('2024-01-02 13:47:53', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('おすすめの勉強法','Java/SQLの覚え方、みんなどうやってる？','99999999-aaaa-bbbb-cccc-000000000001','suzuki', TO_DATE('2025-02-11 10:33', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('今日なに食べる？', 'お昼どうしよーって毎日思ってる', 'b1d3f5a7-9c2e-4a11-8f70-1a2b3c4d5e60', 'まい', TO_DATE('2025-11-11 11:11:11 ', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('やる気でない日あるよね', 'なんもしたくない日ってどうしてる？', 'c2e4a6b8-1d3f-4b22-9a81-2b3c4d5e6f70', 'たくみ', TO_DATE('2026-03-02 01:10', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('なんでも書いていいよ', '制作大変', '14b21f95-9074-4fd8-ac8c-8c489aeb1d48', 'matsui', TO_DATE('2026-03-01 01:10', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO threads (th_title, th_description, th_uid, th_uname, th_date)
    VALUES ('気分転換どうしてる？', '私は紅茶のんでゆっくりします。', '14b21f95-9074-4fd8-ac8c-8c489aeb1d48', 'matsui', TO_DATE('2026-03-03 08:43', 'YYYY-MM-DD HH24:MI:SS'));




INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, '11111111-2222-3333-4444-555555555555', 'Taro', 'とても見やすいUIですね。',TO_DATE('2023-08-05 00:21', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'Hanako', 'CSS書かなくていいの？',TO_DATE('2023-08-05 00:44', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'みゆ', '使いやすい～',TO_DATE('2023-08-05 00:59', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, '11111111-2222-3333-4444-555555555555', '佐藤', 'かっこいい！',TO_DATE('2023-08-05 13:03', 'YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (1, '11111111-2222-3333-4444-555555555555', 'tsubasa', 'Bootstrap初めて知りました。使い方を教えてほしいです。',TO_DATE('2023-08-05 13:17', 'YYYY-MM-DD HH24:MI:SS'));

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

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (4, '11111111-2222-3333-4444-555555555555', 'yamada', 'アウトプット回数ゲーだと思う', TO_DATE('2025-02-11 10:35:10','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (4, 'abcdabcd-abcd-abcd-abcd-abcdabcdabcd', 'yoshida', '短くても毎日触るのが良さそう', TO_DATE('2025-02-11 10:49:40','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (4, '14b21f95-9074-4fd8-ac8c-8c489aeb1d48', 'Yuki', '写経→改造が一番伸びたよ', TO_DATE('2025-02-11 10:50:05','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (5, 'f5b7d9e1-4a6c-4e55-8db4-5e6f708192a3', 'naoya', 'ラーメン一択', TO_DATE('2025-11-11 11:40:34','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (5, '06c8e0f2-5b7d-4f66-9ec5-6f708192a3b4', 'kikuti', 'カレーが安定',TO_DATE('2025-11-11 12:08','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (6, '14b21f95-9074-4fd8-ac8c-8c489aeb1d48', 'matsui' , 'カフェイン入れよ', TO_DATE('2026-03-02 01:10:05','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (6, '28e0a213-7d9f-4188-9ae7-8192a3b4c5d6', 'kenji', '昼寝15分おすすめ', TO_DATE('2026-03-02 01:19:05','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (6, '39f1b324-8e0a-4299-8bf8-92a3b4c5d6e7', 'inoue', 'とりあえず机に座る',TO_DATE('2026-03-02 01:21:05','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
    VALUES (6, '4a02c435-9f1b-43aa-9c09-a3b4c5d6e7f8', 'kitano', '何もしない日も必要', TO_DATE('2026-03-02 01:22:05','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
VALUES (8, '5b13d546-a02c-44bb-8d1a-b4c5d6e7f809', 'suzuki', '散歩するとスッキリするよ', TO_DATE('2026-03-03 08:50:05','YYYY-MM-DD HH24:MI:SS'));

INSERT INTO comments (th_id, cm_uid, cm_uname, cm_talk, cm_date)
VALUES (8, '6c24e657-b13d-45cc-9e2b-c5d6e7f8091a', 'haru', '音楽聴くのが一番',TO_DATE('2026-03-03 08:57:18','YYYY-MM-DD HH24:MI:SS'));


COMMIT;
EXIT