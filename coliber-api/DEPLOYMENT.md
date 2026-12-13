# Despliegue en Supabase y Render

## Supabase

1. Crea un proyecto PostgreSQL en Supabase.
2. En un proyecto nuevo, ejecuta `supabase/schema.sql` una sola vez desde **SQL Editor**. No ejecutes `CREATE DATABASE`: Supabase ya selecciona la base del proyecto. Si ya creaste las tablas, no vuelvas a ejecutar el script completo.
3. En **Connect**, selecciona el pooler de sesión y copia host, puerto, usuario y contraseña. Render puede no alcanzar el endpoint directo de IPv6.
4. Construye `DB_URL` con el host y puerto del pooler:

   `jdbc:postgresql://<host-del-pooler>:<puerto>/postgres?sslmode=require`

   Usa el usuario y la contraseña que muestra Supabase. El usuario del pooler suele incluir el identificador del proyecto.

El esquema incluye la columna `rol`, que necesita la API para autorizar clientes y administradores.

## Render

1. Conecta el repositorio en Render y crea el servicio usando el Blueprint `render.yaml` de la raíz del repositorio.
2. Completa las variables solicitadas: `DB_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRETO` y `CORS_ORIGENES`.
3. Genera un valor aleatorio de al menos 32 caracteres para `JWT_SECRETO`; no uses el mismo valor en otros entornos.
4. Define `CORS_ORIGENES` como los orígenes web que consumirán la API, separados por comas; no agregues rutas ni una barra final.
5. Mantén `DDL_AUTO=validate`. La API valida el esquema al arrancar, pero no intenta modificar la base de producción.

Render proporciona `PORT` automáticamente. Tras desplegar, la documentación OpenAPI queda en `/swagger-ui/index.html`.

## Primer administrador

Registra primero la cuenta del administrador mediante `/api/auth/registro`. Después asigna su rol y fila de administrador en Supabase SQL Editor:

```sql
UPDATE usuario SET rol = 'ADMIN' WHERE correo = '<correo-del-admin>';

INSERT INTO administrador (id_usuario, cargo)
SELECT id_usuario, 'Administrador'
FROM usuario
WHERE correo = '<correo-del-admin>'
  AND NOT EXISTS (
      SELECT 1 FROM administrador
      WHERE id_usuario = usuario.id_usuario
  );
```
