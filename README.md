# Interface Port Architecture - Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen)
![Maven](https://img.shields.io/badge/Maven-3.9+-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)
![Build Status](https://github.com/linunezp/interface-port-architecture-springboot/workflows/CI%2FCD%20Pipeline/badge.svg)
![Coverage](https://img.shields.io/badge/Coverage-93%25-brightgreen)

Proyecto de ejemplo con arquitectura Hexagonal (Puertos y Adaptadores) para gestión de usuarios.

## 🏗️ Arquitectura

Este proyecto implementa la **Arquitectura Hexagonal** (también conocida como Puertos y Adaptadores), que permite mantener el dominio de negocio independiente de los detalles técnicos de infraestructura.

## 🚀 Características

- ✅ **Arquitectura Hexagonal** (Puertos y Adaptadores)
- ✅ **API REST** para gestión de usuarios 
- ✅ **Health Check** endpoint para monitoreo
- ✅ **OpenAPI 3.0** documentación autogenerada
- ✅ **CORS** configurado para aplicaciones web
- ✅ **Tests unitarios** con alta cobertura
- ✅ **MapStruct** para mapeo de objetos
- ✅ **JaCoCo** para cobertura de código

## Ejecutar aplicación

```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## Documentación API (OpenAPI/Swagger)

Una vez ejecutada la aplicación, accede a:

- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **OpenAPI JSON**: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

### Endpoints disponibles:

- `POST /users` - Crear usuario
- `GET /users/{id}` - Obtener usuario por ID
- `GET /health` - Verificar estado de la aplicación

## Tests y cobertura

```bash
# Ejecutar tests
mvn test

# Generar reporte de cobertura
mvn verify

# Ver reporte HTML
open target/site/jacoco/index.html
```

## Configuración CORS

La API está configurada con CORS para permitir peticiones desde aplicaciones web frontend:

### Orígenes permitidos por defecto:
- `http://localhost:*` (cualquier puerto)
- `http://127.0.0.1:*` (cualquier puerto)
- `https://localhost:*` (cualquier puerto)
- `https://127.0.0.1:*` (cualquier puerto)

### Métodos HTTP permitidos:
- `GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`, `PATCH`

### Headers permitidos:
- `Authorization`, `Content-Type`, `Accept`, `Origin`
- Headers de control CORS

### Personalizar configuración:

Edita `src/main/resources/application.properties`:

```properties
cors.allowed-origin-patterns=http://localhost:*,https://midominio.com
cors.allowed-methods=GET,POST,PUT,DELETE
cors.allow-credentials=true
cors.max-age=3600
```

## 📊 Diagramas

Encuentra la vista de arquitectura, clases y secuencias en `docs/architecture.md` (formato Mermaid).

## 💾 Base de datos

- **Desarrollo**: H2 en memoria (automático)
- **Pruebas**: H2 configurada en `src/test/resources/application.properties`
- DDL auto: `create-drop` (tablas se crean y eliminan automáticamente)

## 🤝 Contribución

1. Fork el proyecto
2. Crea tu feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la branch (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

Por favor revisa nuestras [plantillas de issues](.github/ISSUE_TEMPLATE/) y [pull requests](.github/pull_request_template.md).

## 📄 Licencia

Este proyecto está licenciado bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para detalles.

## 🔗 Enlaces útiles

- [Documentación API (Swagger)](http://localhost:8080/swagger-ui.html) - Una vez ejecutada la aplicación
- [Health Check](http://localhost:8080/health) - Estado de la aplicación
- [Arquitectura Hexagonal](https://alistair.cockburn.us/hexagonal-architecture/) - Documentación original
- [Spring Boot](https://spring.io/projects/spring-boot) - Framework oficial

## 📈 Métricas

- **Cobertura de Tests**: 93%
- **Tests Unitarios**: 16
- **Arquitectura**: Hexagonal (Puertos y Adaptadores)
- **Calidad de Código**: Verificada con GitHub Actions
