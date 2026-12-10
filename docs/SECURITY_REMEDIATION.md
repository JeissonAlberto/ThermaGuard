# Remediación de privacidad

- Los informes históricos se sanitizaron y cerraron; el administrador debe eliminar revisiones previas y solicitar retirada de cachés externas cuando corresponda.
- Revocar tokens históricos en GitHub Settings > Developer settings; revisar auditoría y alcance. No incorporar secretos en APK ni BuildConfig.
- Analizar APK antiguos en un entorno aislado y retirar distribuciones afectadas. No afirmar que una versión es segura sin verificar firma y tráfico.
- Validar en dispositivo Android: instalación limpia sin historial ni solicitudes automáticas, opt-in y desactivación, borrado, migración desde versión previa, carrera entre worker y borrado, retención con batería baja, backup y transferencia, y tráfico de actualización GET sin métricas.
- CI debe pasar pruebas, lint, manifiesto y reproducibilidad antes de merge. Los binarios de CI no equivalen a una release firmada; verificar firma, checksum y procedencia antes de distribuir.
