

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_EXAMINATION',
        '', NULL,
        'http://222.252.4.215:7000/cloud/api/v1/his/route?option=#option&code=#code', 1, NULL, '{"status":"code","value":0}',
        '{"status":"code","value": "1,2"}');


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_SUBCLINICAL_PAYMENT',
    '', NULL,
    'http://222.252.4.215:7000/cloud/api/v1/his/get-subclinical-payment?option=#option&code=#code', 1, NULL, '{"status":"code","value":0}',
    '{"status":"code","value": "1,2"}');
