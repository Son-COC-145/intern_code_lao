INSERT INTO [tmed_db].dbo.his_config ([id], [created_at], [createdBy], [last_modified_at], [
                                       field], [mapping], [payload], [VALUE], [his_id], [
                                       created_by], [success_code])
VALUES (1, NULL, NULL, NULL, 'API_LOGIN', '{"accessToken": "data.access_token"}', ' {  "username" : "1",  "password" : "1"}', 'http://27.72.96.95:7000/cloud/api/v1/authen/login', 1, NULL, '{"status":"code","value":0}');
GO
INSERT INTO [tmed_db].dbo.his_config ([id], [created_at], [createdBy], [last_modified_at], [field], [mapping], [payload], [VALUE], [his_id], [created_by], [success_code]) VALUES (2, NULL, NULL, NULL, 'API_LIST_SERVICES', '{"pathRoot": "data","ServiceID": "ServiceID","ServiceName": "ServiceName","GiaDichVu": "GiaDichVu","GiaBHYT": "GiaBHYT"}', NULL, 'http://27.72.96.95:7000/cloud/api/v1/his/appointment/list-service', 1, NULL, '{"status":"code","value":0}');
GO
INSERT INTO [tmed_db].dbo.his_config ([id], [created_at], [createdBy], [last_modified_at], [field], [mapping], [payload], [VALUE], [his_id], [created_by], [success_code]) VALUES (3, NULL, NULL, NULL, 'API_WAITING_ROOM', '{"pathRoot": "data","id": "id","uuid": "uuid","ma": "ma","ten": "ten","diaChi":"diaChi","choKham":"choKham","dangKy":"dangKy","loaiPhongKham":"loaiPhongKham"}', '', 'http://27.72.96.95:7000/cloud/api/v1/his/waiting-room?page=1&size=100&dichVuId=#serviceId', 1, NULL, '{"status":"code","value":0}');
GO
INSERT INTO [tmed_db].dbo.his_config ([id], [created_at], [createdBy], [last_modified_at], [field], [mapping], [payload], [VALUE], [his_id], [created_by], [success_code]) VALUES (10003, NULL, NULL, NULL, 'API_WORKING_DAY', '{"pathRoot": "data","NgayNghi": "NgayNghi"}', '{"ServiceID": #serviceId, "RoomID": #roomId}', 'http://27.72.96.95:7000/cloud/api/v1/his/appointment/list-non-working-day', 1, NULL, '{"status":"code","value":0}');
GO
INSERT INTO [tmed_db].dbo.his_config ([id], [created_at], [createdBy], [last_modified_at], [field], [mapping], [payload], [VALUE], [his_id], [created_by], [success_code]) VALUES (10004, NULL, NULL, NULL, 'API_LIST_TIME', '{"pathRoot":"data","sttKham":"STTKham","thoiGianKham": "ThoiGianKham","isBusy": "IsBusy"}', '{"ServiceID": #serviceId,"RoomID": #roomId,"NgayKham": "#dayCheckIn"}', 'http://27.72.96.95:7000/cloud/api/v1/his/appointment/list-time', 1, NULL, '{"status":"code","value":0}');
GO
INSERT INTO [tmed_db].dbo.his_config ([id], [created_at], [createdBy], [last_modified_at], [field], [mapping], [payload], [VALUE], [his_id], [created_by], [success_code]) VALUES (10005, NULL, NULL, NULL, 'API_BOOKING', '{"pathRoot":"data","SoThuTuKham":"SoThuTuKham","SoHenKham": "SoHenKham","ThoiGianHenKham": "ThoiGianHenKham","PatientID":"PatientID"}', '{"tenNb":"#name","ngaySinh":"#dob","gioiTinh":#gender,"soCanCuoc":"#cmnd","soDienThoai":"#phone""ServiceID":#serviceId,"RoomID":#roomId,

"NgayKham":"#dayCheckIn","PatientID":#patientId,"tinhThanhPhoId":#cityId,"quanHuyenId":#distric,"xaPhuongId":#commune}', 'http://27.72.96.95:7000/cloud/api/v1/his/appointment/execute', 1, NULL, '{"status":"code","value":0}');
GO