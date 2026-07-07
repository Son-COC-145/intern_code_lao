INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_PATIENT_RECORDS', NULL, '{"patientCode": "#patientCode"}', 'http://123.24.132.236:9999/cloud/patient/patient-records', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_PATIENT_INFO', NULL
        , '{"soCccd": "#soCccd", "soDienThoai": "#soDienThoai"}', 'http://123.24.132.236:9999/cloud/patient/info', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');




INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_PATIENT_CODE', NULL, '{"soCccd": "#soCccd", "soDienThoai": "#soDienThoai"}', 'http://123.24.132.236:9999/cloud/patient/get-patient-code', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');





INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_RE_EXAMINATION_PATIENT_CODE', '', NULL, 'http://123.24.132.236:9999/cloud/patient/re-examination/patient-code/#patientCode', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_MEDICAL_HISTORY_PATIENT_CODE', '', NULL, 'http://123.24.132.236:9999/cloud/patient/medical-history/patient-code/#patientCode', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');



INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_INSUARANCE_PATIENT_CODE', '', NULL, 'http://123.24.132.236:9999/cloud/patient/insuarance/patient-code/#patientCode', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');





INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_DOCUMENT', '', NULL, 'http://123.24.132.236:9999/cloud/patient/documents/#vienPhiId', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');



INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_DOCUMENT_VIEW', '', NULL, 'http://123.24.132.236:9999/cloud/patient/document/view/#documentId', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');



INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_CDHA_VIEN_PHI', '', NULL, 'http://123.24.132.236:9999/cloud/patient/cdha/vien-phi/#vienPhiId', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');



-- ========================================================================= --

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_HOSPITAL_FEE_CODE', '', NULL, 'http://123.24.132.236:9999/cloud/patient/patient-record/today/patient-code/#date', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_LIST_VOTE_BN', '', NULL, 'http://123.24.132.236:9999/cloud/patient/tickets/vien-phi/#idPhieu', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_HOSPITAL_FEE_CODE_BEING_TREAD', '', NULL, 'http://123.24.132.236:9999/cloud/patient/patient-record/patient-code/#date', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_PRESCRIPTION', '', NULL, 'http://123.24.132.236:9999/cloud/patient/prescription/vien-phi/#idPrescription', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_SERVICE_DETAIL', '', NULL, 'http://123.24.132.236:9999/cloud/patient/service-status/detail/id-phieu/#serviceId', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_PRESCRIPTION_DETAIL', '', NULL, 'http://123.24.132.236:9999/cloud/patient/prescription/detail/id-phieu/#prescriptionId', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_CHI_PHI_BN', '', NULL, 'http://123.24.132.236:9999/cloud/patient/patient-cost/vien-phi/#chiPhiId', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
    [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_MEDICAL_PUBLIC', '', NULL, 'http://123.24.132.236:9999/cloud/patient/medical-public/vien-phi/#medicalId', 1, NULL, '{"status":"code","value":0}', '{"status":"code","value": "1"}');