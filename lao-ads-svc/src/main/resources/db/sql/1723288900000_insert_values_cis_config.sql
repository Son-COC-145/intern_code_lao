INSERT INTO [tmed_db].dbo.his_config ([created_at], [last_modified_at], [field], [mapping],
                                      [payload], [his_id], [value],
                                      [created_by], [success_code])
VALUES (NULL, NULL, 'API_LOGIN', '{"accessToken": "data.token"}',
        ' {  "username" : "admin",  "password" : "123456a@"}', 2,
        'http://nencer.io.vn:8081/api/User/Login?userName=admin&password=123456a@', NULL,
        '{"status":"code","value":0}');
GO



INSERT INTO [tmed_db].dbo.his_config ([created_at], [last_modified_at], [field], [mapping],
                                      [payload], [VALUE], [his_id], [created_by], [success_code])
VALUES (NULL, NULL, 'API_LIST_SERVICES',
        '{"pathRoot": "data","ServiceID": "id","serviceName": "name","GiaDichVu": "priceService","GiaBHYT": "priceNormal"}',
        '{"serviceGroupId": 1,"page": 1,"pageSize": 100}', 'http://nencer.io.vn:8081/api/ManageService/SearchService', 2, NULL,
        '{"status":"responseCode","value":200}');
GO



INSERT INTO [tmed_db].dbo.his_config ([created_at], [last_modified_at], [field], [mapping],
                                      [payload], [VALUE], [his_id], [created_by], [success_code])
VALUES (NULL, NULL, 'API_WAITING_ROOM',
        '{"pathRoot": "data","id": "id","uuid": "code","ma": "code","ten": "name","diaChi":"diaChi","choKham":"choKham","dangKy":"dangKy","loaiPhongKham":"loaiPhongKham"}',
        NULL,
        'http://nencer.io.vn:8081/api/Room/GetRoomByServiceId/#serviceId',
        2,
        NULL,
        '{"status":"responseCode","value":200}');
GO



INSERT INTO [tmed_db].dbo.his_config ([created_at], [last_modified_at], [field], [mapping],
                                      [payload], [VALUE], [his_id], [created_by], [success_code])
VALUES (NULL, NULL, 'API_WORKING_DAY', '{"pathRoot": "data","NgayNghi": "NgayNghi"}',
        '{"ServiceID": #serviceId, "RoomID": #roomId}',
        'http://27.72.96.95:7000/cloud/api/v1/his/appointment/list-non-working-day', 1, NULL,
        '{"status":"code","value":0}');
GO
INSERT INTO [tmed_db].dbo.his_config ([created_at], [last_modified_at], [field], [mapping],
                                      [payload], [VALUE], [his_id], [created_by], [success_code])
VALUES (NULL, NULL, 'API_LIST_TIME',
        '{"pathRoot":"data","sttKham":"STTKham","thoiGianKham": "ThoiGianKham","isBusy": "IsBusy"}',
        '{"ServiceID": #serviceId,"RoomID": #roomId,"NgayKham": "#dayCheckIn"}',
        'http://27.72.96.95:7000/cloud/api/v1/his/appointment/list-time', 1, NULL,
        '{"status":"code","value":0}');
GO