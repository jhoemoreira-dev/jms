ALTER TABLE usuario DROP CONSTRAINT uk_usuario_matricula;
ALTER TABLE usuario RENAME COLUMN matricula TO matricula_antiga;
ALTER TABLE usuario ADD COLUMN matricula VARCHAR(20);
UPDATE usuario SET matricula = CAST(matricula_antiga AS VARCHAR(20));
ALTER TABLE usuario ALTER COLUMN matricula SET NOT NULL;
ALTER TABLE usuario DROP COLUMN matricula_antiga;
ALTER TABLE usuario ADD CONSTRAINT uk_usuario_matricula UNIQUE (matricula);

ALTER TABLE usuario DROP CONSTRAINT ck_usuario_perfil;
UPDATE usuario SET perfil = 'ADM' WHERE perfil = 'ADMINISTRADOR';
ALTER TABLE usuario ADD CONSTRAINT ck_usuario_perfil CHECK (perfil IN ('ADM', 'COLABORADOR'));

ALTER TABLE usuario ADD COLUMN tentativas_falhas INTEGER NOT NULL DEFAULT 0;
ALTER TABLE usuario ADD COLUMN bloqueado_ate TIMESTAMP;
