 Errores comunes (documentados en `/docs/errores-comunes.md`)
1.1. Error: Unresolved reference: collectAsStateWithLifecycle
**Causa:** No estaba incluida la dependencia de `lifecycle-runtime-compose`.  
**Solución:** Agregar en `build.gradle`:
```gradle
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")  

2. **Error:** notas desaparecen al rotar pantalla.  
   - **Solución:** usar `ViewModel` en vez de guardar lista en un `remember`.  
