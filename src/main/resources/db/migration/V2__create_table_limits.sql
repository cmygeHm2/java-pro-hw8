create table limits
(
    client_id bigint primary key,
    client_limit      numeric(18, 2)
);

INSERT INTO limits (client_id, client_limit)
SELECT generate_series(1, 100) AS client_id, 10000 AS client_limit;