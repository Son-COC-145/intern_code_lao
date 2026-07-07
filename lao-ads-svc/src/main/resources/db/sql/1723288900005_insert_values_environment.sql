SET IDENTITY_INSERT [tmed_db].[dbo].[environment] ON;
SET IDENTITY_INSERT [tmed_db].[dbo].[environment] OFF;

INSERT INTO [tmed_db].[dbo].[environment]
    ([created_at], [created_by], [last_modified_at], [type])
VALUES ('2024-08-18 14:10:04.000000', NULL, '2024-08-18 14:10:04.000000', N'DEV');


INSERT INTO [tmed_db].[dbo].[environment]
    ([created_at], [created_by], [last_modified_at], [type])
VALUES ('2024-08-18 14:10:04.000000', NULL, '2024-08-18 14:10:04.000000', N'PRODUCTION');


INSERT INTO [tmed_db].[dbo].[hospital_environment] ([hospital_id], [environment_id])
SELECT h.id AS hospital_id, e.id AS environment_id
FROM [dbo].[environment] e
         JOIN [dbo].[benh_vien] h ON (h.id < 10 AND e.id = 1)
    OR (h.id >= 10)
