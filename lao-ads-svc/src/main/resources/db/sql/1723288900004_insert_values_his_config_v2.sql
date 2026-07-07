INSERT INTO his_config (created_at,
                        last_modified_at,
                        field,
                        mapping,
                        payload,
                        value,
                        his_id,
                        created_by,
                        success_code,
                        un_authorize_code,
                        encrypt_pass)
SELECT created_at,
       last_modified_at,
       field,
       mapping,
       payload,
       REPLACE(value, '222.252.4.215', '123.24.132.236') AS value,  --old value, new value want to replace
       6                                                 AS his_id, -- New his_id set to 5
       created_by,
       success_code,
       un_authorize_code,
       encrypt_pass
FROM his_config
WHERE his_id = 5;--his id want clone


INSERT INTO his_config (created_at,
                        last_modified_at,
                        field,
                        mapping,
                        payload,
                        value,
                        his_id,
                        created_by,
                        success_code,
                        un_authorize_code,
                        encrypt_pass)
SELECT created_at,
       last_modified_at,
       field,
       mapping,
       payload,
       REPLACE(value, '222.252.4.215', '123.16.53.111') AS value,  --old value, new value want to replace
       7                                                AS his_id, -- New his_id set to 5
       created_by,
       success_code,
       un_authorize_code,
       encrypt_pass
FROM his_config
WHERE his_id = 5;--his id want clone


INSERT INTO his_config (created_at,
                        last_modified_at,
                        field,
                        mapping,
                        payload,
                        value,
                        his_id,
                        created_by,
                        success_code,
                        un_authorize_code,
                        encrypt_pass)
SELECT created_at,
       last_modified_at,
       field,
       mapping,
       payload,
       REPLACE(value, '222.252.4.215', '118.70.185.71') AS value,  --old value, new value want to replace
       8                                                AS his_id, -- New his_id set to 5
       created_by,
       success_code,
       un_authorize_code,
       encrypt_pass
FROM his_config
WHERE his_id = 5;--his id want clone


INSERT INTO his_config (created_at,
                        last_modified_at,
                        field,
                        mapping,
                        payload,
                        value,
                        his_id,
                        created_by,
                        success_code,
                        un_authorize_code,
                        encrypt_pass)
SELECT created_at,
       last_modified_at,
       field,
       mapping,
       payload,
       REPLACE(value, '222.252.4.215', '14.224.142.13') AS value,  --old value, new value want to replace
       9                                                AS his_id, -- New his_id set to 5
       created_by,
       success_code,
       un_authorize_code,
       encrypt_pass
FROM his_config
WHERE his_id = 5;--his id want clone


INSERT INTO his_config (created_at,
                        last_modified_at,
                        field,
                        mapping,
                        payload,
                        value,
                        his_id,
                        created_by,
                        success_code,
                        un_authorize_code,
                        encrypt_pass)
SELECT created_at,
       last_modified_at,
       field,
       mapping,
       payload,
       REPLACE(value, '222.252.4.215', '118.70.128.31') AS value,  --old value, new value want to replace
       10                                               AS his_id, -- New his_id set to 5
       created_by,
       success_code,
       un_authorize_code,
       encrypt_pass
FROM his_config
WHERE his_id = 5;--his id want clone