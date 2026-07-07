

INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_BOOKING',
        '{"pathRoot": "data", "PatientID": "patientId", "id":"id", "patientNumber":"patientNumber", "checkinNumber":"checkinNumber", "checkinTime":"checkinTime"}',
        '{"checkin":{"patientNumber":"#maBenhNhan","serviceObject":"MEDICAL_FEE","type":"EXAMINATION","priority":0,"roomId":"#idPhong","reason":"#lyDoKham","serviceId":1,"checkinTime":"#checkInTime"},"patient":{"name":"#tenBenhNhan","phone":"#sdt","email":"#email","idCardType":"CCCD","patientNumber":"#maBenhNhan","idCard":"#soCanCuoc","gender":"#gioiTinh","birthday":"#ngaySinh","cityId":1,"districtId":9,"wardId":125,"address":"#diaChi","countryCode":"84","ethnic":"K","jobTitle":"job_worker","kcb":""},"patientDetail":{"address":"#diaChi","addressWorkplace":"150 Tr?n v?","jobTitle":"job_worker","company":"Nencer"},"patientInsuranceCard":{"benefitsCode":"","cityCode":"","insCode":"#maBhyt","codeKcbbd":"","nameKcbbd":"","fromDay":"","fromMonth":"","fromYear":"","toDay":"","toMonth":"","toYear":"","addressCard":"","place":"","lineKcb":"","isInLine":true,"rate":0,"exemptionDay":"","exemptionMonth":"","exemptionYear":"","fiveNDay":"","fiveNMonth":"","fiveNYear":"","isHavingCard":0,"isDebt":0,"isGnc":0},"patientPrehistoric":[],"patientRelation":[]}
', 'http://nencer.io.vn:8081/api/Checkin/Create', 2, NULL, '{"status":"responseCode","value":200}',
        NULL);
GO



INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_PROVINCE',
        '{"pathRoot": "data","id": "id","uuid": "uuid","ma": "code","ten": "name","vietTat": "name"}', NULL,
        'http://nencer.io.vn:8081/api/Local/GetAllCityByCountryCode/84', 2, NULL,
        '{"status":"responseCode","value":"200"}',
        NULL);
GO


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_DISTRICT',
        '{"pathRoot": "data","id": "id","uuid": "uuid","ma": "code","ten": "name","vietTat": "name"}', NULL,
        'http://nencer.io.vn:8081/api/Local/GetAllDistrictByCityCode/#provinceId', 2, NULL,
        '{"status":"responseCode","value":200}', NULL);
GO


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_COMMUNE',
        '{"pathRoot": "data","id": "id","uuid": "uuid","ma": "code","ten": "name","vietTat": "name"}', NULL,
        'http://nencer.io.vn:8081/api/Local/GetAllWardBy/#districtId/#cityId', 2, NULL,
        '{"status":"responseCode","value": 200}', NULL);
GO


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_PATIENT',
        '{"pathRoot": "data", "PatientID": "patientNumber", "name": "name", "phone": "phone", "email": "email", "idCardType": "idCardType", "patientNumber": "patientNumber", "credit": "credit", "image": "image", "idCard": "idCard", "issuePlace": "issuePlace", "issueDate": "issueDate", "type": "type", "gender": "gender", "dayBorn": "dayBorn", "monthBorn": "monthBorn", "yearBorn": "yearBorn", "birthday": "birthday", "lang": "lang", "cityId": "cityId", "districtId": "districtId", "wardId": "wardId", "partnerId": "partnerId", "address": "address", "countryCode": "countryCode", "nationality": "nationality", "postCode": "postCode", "ethnic": "ethnic", "detailObject": "detailObject", "jobTitle": "jobTitle", "createdAt": "createdAt", "updatedAt": "updatedAt", "kcb": "kcb" }',
        '{"phone":"#soDienThoai"}',
        'http://nencer.io.vn:8081/api/Patient/List', 2, NULL, '{"status":"responseCode","value":200}', NULL);
GO



INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_SUBLINNICAL_PAYMENT',
        '{"pathRoot": "data","maHoaDonDienTu": "maHoaDonDienTu"}', NULL,
        'http://27.72.96.95:7000/api/v1/his/sublinical-payment', 1, NULL, '{"status":"code","value":0}',
        '{"status":"code","value": "1,2"}');
GO


INSERT INTO [tmed_db].[dbo].[his_config] ([created_at], [last_modified_at], [field], [mapping], [payload], [value],
                                          [his_id], [created_by], [success_code], [un_authorize_code])
VALUES (NULL, NULL, 'API_GET_SUBLINNICAL_PAYMENT',
        '{"pathRoot":"data","maHoSo":"maHoSo","ngayLap":"ngayLap","trangThaiThanhToan":"trangThaiThanhToan","tenNb":"tenNb","ngaySinh":"ngaySinh","gioiTinh":"gioiTinh","soDienThoai":"soDienThoai","diaChi":"diaChi","maNb":"maNb","maTheBhyt":"maTheBhyt","uuTien":"uuTien","nbDichVu":"nbDichVu","tinhThanhPhoId":"tinhThanhPhoId","quanHuyenId":"quanHuyenId","xaPhuongId":"xaPhuongId","tongTien":"tongTien"}',
        NULL,
        'http://27.72.96.95:7000/api/v1/his/get-sublinical-payment?option=#option&code=#code', 1, NULL,
        '{"status":"code","value":0}',
        '{"status":"code","value": "1,2"}');
GO