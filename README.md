**EJECUCIÓN PASO A PASO**
1. Clonar el repositorio: Click derecho en el escritorio > git bash > copiar: git clone https://github.comhttps://github.com/apiigz/HaxLauncher-DS-WU.git > SHIFT + INSERT en git bash.
2. Abrir el proyecto en Apache NetBeans.
3. Una vez dentro ejecutarla (construirla y depurarla). 
4. Por defecto "equipos.txt" tiene datos ya cargados, así que en el primer cuadro te preguntará si querés o no continuar con estos datos.

EN CASO DE "si":

1. Podes navegar por todas las opciones presentes, desde simular el torneo hasta sancionar un equipo, sumar puntos manualmente, agregar equipos, y demás.
2. Lo principal es simular, así que apretar click en está opción (o en la del menú superior).
3. Una vez se empiece a simular aparecerá fecha por fecha los acontecimientos.
4. A medida que se armen las finales, en la última de todas estarán los ganadores de cada torneo.
5. Los equipos se reiniciarán a 100 puntos, y todos aquellos sancionados ya no lo estarán (en caso de haber estado).

EN CASO DE "no":

1. Los torneos no se pueden simular si no hay un mínimo de tres equipos en condiciones (clasificables y no sancionados).
2. Por lo tanto deberá de agregar manualmente cada equipo desde la opción lateral "INSCRIBIR EQUIPO"
3. Se le pedirán los datos y vas a tener que rellenarlos con lo pedido. 
4. En caso de tener tres equipos o más, en cada juego, podrá simular con normalidad, y podrá seguir el flujo de "EN CASO DE 'si'".
5. Caso contrario solo podrá simular los torneos de cada juego donde hayan tres equipos, o más, en condiciones.

**USO DE LA IA**

Para no mandar las respuestas y hacer demasiado largo este README.md voy a enumerar los prompts que yo (Gastón) utilicé, además de dónde y en qué contexto:

**STITCH (ia para interfaz)**

** "Necesito hacer cuatro pantallas para una aplicación de una simulación de torneo de esports. Quiero que sea simple, y que tomes el diseño de los controladores de 
Apache NetBeans, Java Swing. No hagas diseños excesivamente llamativos, mantenete simple como si un estudiante lo hubiera hecho solo con los controladores gráficos que tiene a mano en NetBeans.
Respeta cada uno de los controladores que se nombran en la descripción que se dan, y no agregues demás. No agregués labels por qué si o ningun dato que no te haya pedido.
Aplica conceptos de UI/UX, cómo el 60-30-10, Heurísticas de Nielsen, ley de Hick, de Miller, y de Fitts, cómo así los principios WCAG y 
demás para mantener al usuario con una buena pantalla. El color principal va a ser un azul claro... (debajo le pase todos los controladores UI a usar)
Pantalla 1: Gestión de Inscriptos (CARD_INSCRIPTOS)

Barra superior de filtros (arriba de la tabla):
JTextField de búsqueda con etiqueta visible ("Buscar por Tag o ID:").
JComboBox selector de juego ("Todos los juegos", "League of Legends", etc.).
Botón primario destacado (+ Nueva Inscripción).

(y así con todas las pantallas que ya tomé en cuenta, que son cuatro.)
"

**GEMINI (consultas generales)**

 ** Prompt para el contexto general (inicio de chat): 
 
"Estoy actualmente a punto de iniciar con un proyecto de Java con Swing, lo planifiqué en Notebook y pedí que hiciera un resumen de este en base a todo lo que tiene que tener 
(en base a la materia que curse, ya que es un final), te pasó todo lo que me dijo para que vos lo sepas y me puedas ayudar:

> Contexto del proyecto (Evaluación Final — Interfaz Gráfica, 2026) Necesito desarrollar y pulir más que todo, en base a lo que ya cree, una aplicación de escritorio en Java con Swing (en NetBeans) 
sobre el tema Simulador de Torneos de Esports, cumpliendo estrictamente con las convenciones, arquitectura y contenidos vistos en la cursada.

> Reglas de entrega y evaluación
El proyecto se entrega en Google Drive (carpeta Apellido_Nombre) y vale el 60% de la nota final (el otro 40% es un cuestionario teórico de 20 preguntas; mínimo 55/100 en cada parte para aprobar con 4) [1].
Diseño en Figma (opcional, suma como extra): usar Frames, Auto Layout (Shift+A) y respetar jerarquía visual y wireframes [4].
> 2. Requisitos técnicos obligatorios y lo visto en la materia

Arquitectura MVC + DAO en 5 paquetes separados (modelo, vista, controlador, dao, principal) [7][8]:
modelo: Clases del dominio, enum, interfaces, colección principal, fábrica de objetos y reglas de negocio [7]. Prohibido importar javax.swing o referenciar a la vista/controlador [7][11].

etc (es demasiado largo el contexto que cree, y perfeccioné en notebook para Gemini)."

** Prompt para generar simulación automática y no por fechas (lo hacía fecha por fecha y era agobiante):

"Tengo este código que genera una simulación automática de un Ecosistema (código), y el contexto es... (más código que no voy a pegar en este README.md). Actualmente mi Torneo.java, y el controlador
no permiten que pueda simular automáticamente los torneos sin tener que estar yo simulando fecha por fecha. En base al contexto que te di al principio, podes ayudarme a hacer que ahora mi proyecto
simule automáticamente? Va a haber un timer de 1 segundo para cada evento, además de que al tener 500 puntos un equipo este no compite más, y se mostrará un mensaje, ya que estará esperando la final.
Cuando esten todas las finales ya armadas habrá un último evento dónde se informe de los ganadores de cada torneo. Tengo también una función que verifica que efectivamente se puede disputar un torneo
(ya que hay tres o más participantes en condiciones), así que esté se va a ejecutar al inicio de la simulación. Además, cuando acabe, todos los equipos sancionados volverán a estar disponibles
y todos los puntos se resetearan a 100."

** Prompt para generar todo lo realizado en Figma y Stitch en Swing a través de código, en VentanaPrincipal, para no andar arrastrando controladores UI:

"En vez de perder tiempo realizando todas las ventanas una por una en el diseñador de Apache NetBeans, me gustaría que dentro del mismo paquete de vista realicemos todas estás a través de código.
En mi Google Drive tenes una carpeta llamada "Esports - Interfaz", dónde está el figma en imagen y con instrucciones creadas en stitch, podrías generarme el código para el archivo 
"VentanaPrincipal.java", en la carpeta de vista, para poder tener las ventanas sin tener que hacerla de forma tediosa yo, y evitar errores a la hora de crearlas?"

** Prompt para realizar los gráficos de barras:

"Tengo un archivo en vista llamado "GraficoBarrasPanel.java", y no estaría sabiendo cómo adaptarlo. Básicamente quiero que los gráficos que diseñe en figma efectivamente anden, y para ello quiero que este en
la vista para separarlo del resto de paquetes (ya que es acá donde debe estar). Tengo entendido que debo de usar Graphics2D, verdad? Si es así, podrías darme una breve explicación y, de paso
generarme el código para completar este archivo?"

**FUENTES EXTERNAS UTILIZADAS**

Las únicas fuentes externas utilizadas fueron Gemini y Stitch, ambas de Google.
Si hablamos de la información de los equipos y juegos, todo se realizó con una busqueda en Google y del conocimiento que ya disponía.

Espero que la documentación sea de su agrado, profe.
