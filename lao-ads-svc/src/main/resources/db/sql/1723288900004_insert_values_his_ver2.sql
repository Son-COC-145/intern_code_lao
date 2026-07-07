INSERT INTO [tmed_db].[dbo].[benh_vien]
([created_at], [created_by], [last_modified_at], [key_vien], [ten_vien], [ten_viet_tat], [sdt], [mo_ta],
 [mo_ta_dia_chi], [trang_thai], [his_id])
VALUES ('2024-08-18 14:10:04.000000', NULL, '2024-08-18 14:10:04.000000', '26cbb9cb5937e9c80265182f9d08a71a',
        N'BỆNH VIỆN ĐK HUYỆN MỸ ĐỨC', N'BỆNH VIỆN ĐK HUYỆN MỸ ĐỨC', '1900886697',
        N'Số 89, Phố Thọ Sơn, TT. Đại Nghĩa, Mỹ Đức, Hà Nội', N'Số 89, Phố Thọ Sơn, TT. Đại Nghĩa, Mỹ Đức, Hà Nội', 1,
        6);

INSERT INTO [tmed_db].[dbo].[benh_vien]
([created_at], [created_by], [last_modified_at], [key_vien], [ten_vien], [ten_viet_tat], [sdt], [mo_ta],
 [mo_ta_dia_chi], [trang_thai], [his_id])
VALUES ('2024-08-18 14:10:04.000000', NULL, '2024-08-18 14:10:04.000000', '26cbb9cb5937e9c80265182f9d08a71a',
        N'BỆNH VIỆN ĐA KHOA VÂN ĐÌNH', N'BỆNH VIỆN ĐA KHOA VÂN ĐÌNH', '1900571238',
        N'Số 1 - Thanh Ấm - TT Vân Đình - Ứng Hòa - Hà Nội', N'Số 1 - Thanh Ấm - TT Vân Đình - Ứng Hòa - Hà Nội', 1,
        7);

INSERT INTO [tmed_db].[dbo].[benh_vien]
([created_at], [created_by], [last_modified_at], [key_vien], [ten_vien], [ten_viet_tat], [sdt], [mo_ta],
 [mo_ta_dia_chi], [trang_thai], [his_id])
VALUES ('2024-08-18 14:10:04.000000', NULL, '2024-08-18 14:10:04.000000', '26cbb9cb5937e9c80265182f9d08a71a',
        N'BỆNH VIỆN ĐA KHOA SÓC SƠN', N'BỆNH VIỆN ĐA KHOA SÓC SƠN', '02435953784',
        N'Số 18 - Đường Bệnh viện - Tiên Dược - Sóc Sơn - Hà Nội',
        N'Số 18 - Đường Bệnh viện - Tiên Dược - Sóc Sơn - Hà Nội', 1,
        8);


INSERT INTO [tmed_db].[dbo].[benh_vien]
([created_at], [created_by], [last_modified_at], [key_vien], [ten_vien], [ten_viet_tat], [sdt], [mo_ta],
 [mo_ta_dia_chi], [trang_thai], [his_id])
VALUES ('2024-08-18 14:10:04.000000', NULL, '2024-08-18 14:10:04.000000', '26cbb9cb5937e9c80265182f9d08a71a',
        N'BỆNH VIỆN C', N'BỆNH VIỆN C', '(0208)3 862224',
        N'Số 595 đường Trần Hưng Đạo, Phường Phố Cò, Thành phố Sông Công, Tỉnh Thái Nguyên',
        N'Số 595 đường Trần Hưng Đạo, Phường Phố Cò, Thành phố Sông Công, Tỉnh Thái Nguyên', 1,
        9);


INSERT INTO [tmed_db].[dbo].[benh_vien]
([created_at], [created_by], [last_modified_at], [key_vien], [ten_vien], [ten_viet_tat], [sdt], [mo_ta],
 [mo_ta_dia_chi], [trang_thai], [his_id])
VALUES ('2024-08-18 14:10:04.000000', NULL, '2024-08-18 14:10:04.000000', '26cbb9cb5937e9c80265182f9d08a71a',
        N'BỆNH VIỆN ĐA KHOA HÒE NHAI', N'BỆNH VIỆN ĐA KHOA HÒE NHAI', '024.3927.2980',
        N'Số 34 phố Hòe Nhai, phường Nguyễn Trung Trực, quận Ba Đình, TP Hà Nội',
        N'Số 34 phố Hòe Nhai, phường Nguyễn Trung Trực, quận Ba Đình, TP Hà Nội', 1,
        10);


--------------------------------------------


INSERT INTO [tmed_db].[dbo].[his] ([created_at], [created_by], [last_modified_at], [ip], [ten], [ten_benh_vien],
                                   [type_his])
VALUES (NULL, NULL, NULL, '123.24.132.236', 'MY_DUC_HIS', 'Mỹ Đức', 'HIS');
GO

INSERT INTO [tmed_db].[dbo].[his] ([created_at], [created_by], [last_modified_at], [ip], [ten], [ten_benh_vien],
                                   [type_his])
VALUES (NULL, NULL, NULL, '123.16.53.111', 'VAN_DINH_HIS', 'Vân Đình', 'HIS');
GO

INSERT INTO [tmed_db].[dbo].[his] ([created_at], [created_by], [last_modified_at], [ip], [ten], [ten_benh_vien],
                                   [type_his])
VALUES (NULL, NULL, NULL, '118.70.185.71', 'SOC_SON_HIS', 'Sóc Sơn', 'HIS');
GO

INSERT INTO [tmed_db].[dbo].[his] ([created_at], [created_by], [last_modified_at], [ip], [ten], [ten_benh_vien],
                                   [type_his])
VALUES (NULL, NULL, NULL, '14.224.142.13', 'C_HIS', 'C', 'HIS');
GO

INSERT INTO [tmed_db].[dbo].[his] ([created_at], [created_by], [last_modified_at], [ip], [ten], [ten_benh_vien],
                                   [type_his])
VALUES (NULL, NULL, NULL, '118.70.128.31', 'HOE_NHAI_HIS', 'HÒE NHAI', 'HIS');
GO

















