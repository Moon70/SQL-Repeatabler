IF NOT EXISTS (
    SELECT 1
    FROM sys.default_constraints
    WHERE name = 'constraint1_name'
)
BEGIN
    ALTER TABLE [table1_name]
        ADD CONSTRAINT constraint1_name DEFAULT (0) FOR [FOO];
END;
