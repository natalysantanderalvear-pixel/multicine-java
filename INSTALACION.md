# 🚀 GUÍA DE INSTALACIÓN COMPLETA - MULTICINE

## 📋 TABLA DE CONTENIDOS

1. [Requisitos](#requisitos)
2. [Paso 1: Descargar dependencias](#paso-1-descargar-dependencias)
3. [Paso 2: Crear estructura de carpetas](#paso-2-crear-estructura)
4. [Paso 3: Agregar JAR a NetBeans](#paso-3-agregar-jar)
5. [Paso 4: Instalar MongoDB](#paso-4-instalar-mongodb)
6. [Paso 5: Copiar archivos](#paso-5-copiar-archivos)
7. [Paso 6: Ejecutar la aplicación](#paso-6-ejecutar)

---

## ✅ Requisitos

- ✅ Java 8 o superior
- ✅ NetBeans (cualquier versión)
- ✅ MongoDB (instalado y ejecutándose)
- ✅ Navegador web para descargar

---

## Paso 1: Descargar dependencias

### Opción A: Descarga automática

1. Ve a https://mvnrepository.com/
2. Busca en la caja de búsqueda: `mongodb-driver-sync`
3. Selecciona version **4.10.1**
4. Descarga el archivo `.jar`

### Opción B: Enlaces directos

Descarga estos archivos directamente:

- **mongodb-driver-sync-4.10.1.jar**
  ```
  https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.10.1/mongodb-driver-sync-4.10.1.jar
  ```

- **bson-4.10.1.jar**
  ```
  https://repo1.maven.org/maven2/org/mongodb/bson/4.10.1/bson-4.10.1.jar
  ```

- **mongodb-driver-core-4.10.1.jar**
  ```
  https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-core/4.10.1/mongodb-driver-core-4.10.1.jar
  ```

---

## Paso 2: Crear estructura

En tu carpeta de proyecto `multicine-java`, crea esta estructura:

```
multicine-java/
├── lib/
│   ├── mongodb-driver-sync-4.10.1.jar
│   ├── bson-4.10.1.jar
│   └── mongodb-driver-core-4.10.1.jar
├── src/
│   └── cine/
│       ├── model/
│       │   ├── Pelicula.java
│       │   ├── Usuario.java
│       │   ├── Reserva.java
│       │   ├── Funcion.java
│       │   ├── Sala.java
│       │   ├── Asiento.java
│       │   ├── Boleto.java
│       │   └── DataManager.java
│       ├── controller/
│       │   ├── CineController.java
│       │   └── PagoController.java
│       ├── view/
│       │   ├── VentanaCine.java
│       │   ├── VentanaPrincipal.java
│       │   ├── CarteleraPanel.java
│       │   ├── PerfilPanel.java
│       │   ├── SnacksPanel.java
│       │   ├── AsientoPanel.java
│       │   ├── PagoDialog.java
│       │   ├── AgregarPeliculaPanel.java
│       │   └── AgregarPeliculaDialog.java
│       ├── db/
│       │   ├── MongoDBConnection.java
│       │   └── PeliculaRepository.java
│       ├── utils/
│       │   └── GeneradorQR.java
│       └── Cine.java
├── build.xml
└── nbproject/
```

---

## Paso 3: Agregar JAR a NetBeans

### Opción 1: Mediante GUI

1. Abre tu proyecto en NetBeans
2. Click derecho en el proyecto → **Properties**
3. En la ventana Properties, ve a la pestaña **Libraries**
4. Busca la sección **Compile** o **Classpath**
5. Click en **Add JAR/Folder**
6. Navega a tu carpeta `lib/`
7. Selecciona los 3 archivos JAR:
   - mongodb-driver-sync-4.10.1.jar
   - bson-4.10.1.jar
   - mongodb-driver-core-4.10.1.jar
8. Click en **Open** y luego **OK**

### Opción 2: Editar build.xml

Abre `build.xml` y busca la línea:

```xml
<path id="project.classpath">
```

Agrega:

```xml
<fileset dir="lib">
    <include name="*.jar"/>
</fileset>
```

---

## Paso 4: Instalar MongoDB

### Windows

1. Descarga el instalador desde: https://www.mongodb.com/try/download/community
2. Ejecuta el instalador (`.msi`)
3. Sigue las instrucciones de instalación
4. Abre **Command Prompt**
5. Ejecuta:
   ```bash
   mongod
   ```
   Deberías ver mensajes diciendo que MongoDB está escuchando en `127.0.0.1:27017`

### macOS

```bash
# Instala Homebrew si no lo tienes
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Instala MongoDB
brew tap mongodb/brew
brew install mongodb-community

# Inicia el servicio
brew services start mongodb-community

# Verifica que está corriendo
mongosh
```

### Linux (Ubuntu/Debian)

```bash
# Importa la clave GPG
wget -qO - https://www.mongodb.org/static/pgp/server-5.0.asc | sudo apt-key add -

# Agrega el repositorio
echo "deb [ arch=amd64,arm64 ] https://repo.mongodb.org/apt/ubuntu focal/mongodb-org/5.0 multiverse" | sudo tee /etc/apt/sources.list.d/mongodb-org-5.0.list

# Actualiza e instala
sudo apt-get update
sudo apt-get install -y mongodb-org

# Inicia el servicio
sudo systemctl start mongod

# Verifica que está corriendo
mongosh
```

### Verificar que MongoDB funciona

En cualquier SO, abre una terminal y ejecuta:

```bash
mongosh
```

Deberías ver algo como:

```
mongosh 1.x.x
Connecting to: mongodb://127.0.0.1:27017/?directConnection=true&serverSelectionTimeoutMS=2000&appName=mongosh+1.x.x
using MongoDB 5.x.x
>
```

Si ves el prompt `>`, ¡MongoDB está funcionando! Escribe `exit` para salir.

---

## Paso 5: Copiar archivos

### Archivos que necesitas reemplazar/actualizar:

#### 1. **src/cine/model/Pelicula.java**
   - REEMPLAZA el archivo existente con el código actualizado
   - Este archivo ahora soporta imágenes en binario

#### 2. **src/cine/db/PeliculaRepository.java** (NUEVO)
   - CREA este archivo en la carpeta `src/cine/db/`
   - Maneja todas las operaciones CRUD con MongoDB

#### 3. **src/cine/controller/CineController.java**
   - REEMPLAZA el archivo existente
   - Ahora integra MongoDB

#### 4. **src/cine/view/AgregarPeliculaDialog.java**
   - REEMPLAZA el archivo existente
   - Ahora guarda imágenes en MongoDB

---

## Paso 6: Ejecutar

### Método 1: NetBeans

1. Abre NetBeans
2. Abre tu proyecto `multicine-java`
3. Click en **Run** → **Run Project** (o presiona **F6**)

### Método 2: Línea de comandos

```bash
cd C:\path\to\multicine-java
java -cp "src:lib/*" cine.Cine
```

### Método 3: Ejecutable

```bash
cd multicine-java
ant run
```

---

## ✅ Verificación

Si todo está bien:

1. ✅ Verás la ventana de MULTICINE
2. ✅ En la consola verás: `✅ X películas cargadas de MongoDB`
3. ✅ Puedes agregar películas con imágenes
4. ✅ Las imágenes se guardan en MongoDB

---

## 🐛 Solución de problemas

### Error: "Cannot find symbol: MongoDBConnection"

**Solución:** Verifica que:
- ✅ Los JAR están en la carpeta `lib/`
- ✅ Agregaste los JAR en NetBeans (Properties → Libraries)
- ✅ Sincronizaste el proyecto (Clean and Build)

### Error: "MongoDB not found"

**Solución:**
- ✅ Verifica que MongoDB está ejecutándose:
  ```bash
  mongosh
  ```
- ✅ Si no funciona, reinicia MongoDB:
  ```bash
  mongod
  ```

### Las imágenes no se muestran

**Solución:**
- ✅ Verifica que la imagen es JPEG, PNG o GIF
- ✅ El tamaño máximo recomendado es 5MB
- ✅ En la consola debería ver: `✅ Imagen cargada: ...`

### Error: "Address already in use"

**Solución:** MongoDB ya está corriendo en otro proceso
```bash
# Windows
netstat -ano | findstr :27017
kill <PID>

# Mac/Linux
lsof -i :27017
kill <PID>
```

---

## 📞 Soporte

Si tienes problemas:

1. Verifica la consola de NetBeans para mensajes de error
2. Asegúrate que MongoDB está corriendo
3. Comprueba que todos los JAR están agregados
4. Haz un **Clean and Build** en NetBeans

---

## 🎉 ¡Listo!

Ya tienes todo configurado. Ahora puedes:

- ✅ Agregar películas con imágenes
- ✅ Las imágenes se guardan en MongoDB
- ✅ Ver el catálogo de películas
- ✅ Seleccionar asientos
- ✅ Procesar pagos

¡Disfruta usando MULTICINE! 🎬🍿
