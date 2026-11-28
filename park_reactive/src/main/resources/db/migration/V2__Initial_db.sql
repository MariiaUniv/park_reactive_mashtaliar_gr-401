-- Власник парку (Owner)
CREATE TABLE owner (
    id         bigserial     NOT NULL,
    first_name varchar(100)  NOT NULL,
    last_name  varchar(100)  NOT NULL,
    email      varchar(150)
);

-- Лісник (Forester)
CREATE TABLE forester (
    id         bigserial     NOT NULL,
    first_name varchar(100)  NOT NULL,
    last_name  varchar(100)  NOT NULL,
    phone      varchar(20),
    zone       varchar(100)                -- ділянка парку
);

-- Рослина (Plant)
CREATE TABLE plant (
    id        bigserial     NOT NULL,
    name      varchar(200)  NOT NULL,      -- напр. "Дуб звичайний"
    kind      varchar(20)   NOT NULL,      -- PlantKind
    zone      varchar(100),
    condition varchar(20)   NOT NULL DEFAULT 'PLANNED'  -- PlantCondition
);

-- Вказівка власника лісникові (ParkTask)
CREATE TABLE park_task (
    id          bigserial     NOT NULL,
    owner_id    bigint        NOT NULL,
    forester_id bigint        NOT NULL,
    plant_id    bigint,                    -- для висадки рослина може ще не існувати
    action      varchar(30)   NOT NULL,    -- ActionType
    description varchar(1000),
    deadline    date,
    status      varchar(20)   NOT NULL DEFAULT 'ASSIGNED'  -- TaskStatus
);

-- Звіт лісника + підтвердження власника (WorkReport)
CREATE TABLE work_report (
    id           bigserial     NOT NULL,
    task_id      bigint        NOT NULL,
    forester_id  bigint        NOT NULL,
    text         varchar(2000) NOT NULL,
    reported_at  timestamp     NOT NULL DEFAULT now(),
    confirmed    boolean       NOT NULL DEFAULT false,
    owner_comment varchar(1000),
    confirmed_at timestamp
);

-- ---------- Первинні ключі ----------
ALTER TABLE owner       ADD PRIMARY KEY (id);
ALTER TABLE forester    ADD PRIMARY KEY (id);
ALTER TABLE plant       ADD PRIMARY KEY (id);
ALTER TABLE park_task   ADD PRIMARY KEY (id);
ALTER TABLE work_report ADD PRIMARY KEY (id);

-- ---------- Унікальність ----------
ALTER TABLE owner ADD CONSTRAINT uq_owner_email UNIQUE (email);

-- ---------- Допустимі значення enum-ів ----------
ALTER TABLE plant ADD CONSTRAINT chk_plant_kind
    CHECK (kind IN ('TREE', 'SHRUB', 'FLOWER', 'LAWN'));
ALTER TABLE plant ADD CONSTRAINT chk_plant_condition
    CHECK (condition IN ('HEALTHY', 'SICK', 'DRY', 'PLANNED', 'REMOVED'));
ALTER TABLE park_task ADD CONSTRAINT chk_task_action
    CHECK (action IN ('PLANTING', 'TREATMENT', 'ARTISTIC_TRIMMING', 'DESTRUCTION'));
ALTER TABLE park_task ADD CONSTRAINT chk_task_status
    CHECK (status IN ('ASSIGNED', 'REPORTED', 'CONFIRMED'));

-- ---------- Зовнішні ключі (зв'язки) ----------
-- Власник 1 : N вказівки
ALTER TABLE park_task
    ADD CONSTRAINT fk_task_owner_id
    FOREIGN KEY (owner_id) REFERENCES owner(id);
-- Лісник 1 : N вказівки
ALTER TABLE park_task
    ADD CONSTRAINT fk_task_forester_id
    FOREIGN KEY (forester_id) REFERENCES forester(id);
-- Рослина 1 : N вказівки
ALTER TABLE park_task
    ADD CONSTRAINT fk_task_plant_id
    FOREIGN KEY (plant_id) REFERENCES plant(id);
-- Вказівка 1 : N звіти
ALTER TABLE work_report
    ADD CONSTRAINT fk_report_task_id
    FOREIGN KEY (task_id) REFERENCES park_task(id) ON DELETE CASCADE;
-- Лісник 1 : N звіти
ALTER TABLE work_report
    ADD CONSTRAINT fk_report_forester_id
    FOREIGN KEY (forester_id) REFERENCES forester(id);

-- ---------- Тестові дані ----------
INSERT INTO owner (first_name, last_name, email) VALUES
    ('Олександр', 'Коваленко', 'owner@park.ua');

INSERT INTO forester (first_name, last_name, phone, zone) VALUES
    ('Іван',   'Петренко', '+380501112233', 'Північна алея'),
    ('Марина', 'Шевчук',   '+380671234567', 'Центральний сквер');

INSERT INTO plant (name, kind, zone, condition) VALUES
    ('Дуб звичайний',  'TREE',   'Північна алея',     'HEALTHY'),
    ('Туя західна',    'SHRUB',  'Центральний сквер', 'HEALTHY'),
    ('Каштан кінський','TREE',   'Північна алея',     'SICK'),
    ('Троянди',        'FLOWER', 'Центральний сквер', 'PLANNED');

INSERT INTO park_task (owner_id, forester_id, plant_id, action, description, deadline, status) VALUES
    (1, 1, 3, 'TREATMENT',         'Обробити каштан від мінуючої молі', '2026-12-05', 'REPORTED'),
    (1, 2, 2, 'ARTISTIC_TRIMMING', 'Сформувати тую у формі кулі',       '2026-12-10', 'ASSIGNED'),
    (1, 2, 4, 'PLANTING',          'Висадити 20 кущів троянд біля фонтану', '2027-04-15', 'ASSIGNED');

INSERT INTO work_report (task_id, forester_id, text, confirmed) VALUES
    (1, 1, 'Каштан оброблено інсектицидом, повторна обробка через 14 днів', false);
