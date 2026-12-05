package com.subjunctify

// The content of the Catalan verbs course: one lesson per verb for the 20 most common verbs, roughly
// from most to least common, in the present tense and in everyday sentences. It's ported from the
// sibling web project (../catalan/src/lessons/verbs), keeping its lesson and sentence IDs and its
// Catalan answers, with the prompts and notes in Spanish from Spain. It uses the post-2017 spelling
// ("soc", "dona", "vens"), accepting the older accented forms too. See Exercise for the `{a|b}`
// answer syntax, and Explanation in MainActivity for the markup used in the notes.

private const val IRREGULAR = "Irregulares"
private const val REGULAR_AR = "Regulares en -ar"

private fun ex(id: String, spanish: String, pattern: String, vararg alsoAccepted: String) =
    Exercise(id, spanish, pattern, *alsoAccepted)

val catalanVerbLessons: List<Lesson> = listOf(
    Lesson(
        id = "ca-verb-lesson-01",
        title = "Ser: ser",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Ser** dice qué es algo o alguien: la identidad, el origen, la profesión, el carácter, la hora y el día.

            ## Presente
            | jo          soc
            | tu          ets
            | ell/ella    és
            | nosaltres   som
            | vosaltres   sou
            | ells/elles  són
            Los libros antiguos escriben **sóc**. Desde la reforma ortográfica de 2017 es **soc**.

            ## Cuándo se usa
            - Quién o qué: **Soc** professora. **Qui és?**
            - De dónde: **Són** de València.
            - Cómo es: **És** molt alta. **No és** car.
            - La hora y el día: **És** la una. **Són** les tres. Avui **és** dilluns.
            - Dónde está un lugar o un acontecimiento: L'estació **és** a prop. La festa **és** a casa de la Marta.

            ## ¿Ser o estar?
            **Ser** es lo que algo es. **Estar** es cómo está ahora: **És** simpàtic (es simpático), **està** cansat (está cansado). Pero, a diferencia del español, la ubicación se expresa a menudo con **ser**: L'estació **és** a prop. La estación está cerca. Lo verás en la siguiente lección.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-001", "Soy profesor.", "{|Jo }{soc|sóc} {professor|professora}."),
            ex("ca-verb-002", "¿Eres de Girona?", "{|Tu }ets de Girona?"),
            ex("ca-verb-003", "Mi hermana es muy alta.", "La meva germana és molt alta."),
            ex("ca-verb-004", "Somos amigos.", "{|Nosaltres }som {amics|amigues}."),
            ex("ca-verb-005", "¿Sois estudiantes?", "{|Vosaltres }sou estudiants?"),
            ex("ca-verb-006", "Son de Valencia.", "{|Ells |Elles }són de València."),
            ex("ca-verb-007", "¿Qué hora es? Es la una.", "Quina hora és? És la una."),
            ex("ca-verb-008", "Son las tres.", "Són les tres."),
            ex("ca-verb-009", "¿Quién es?", "Qui és?"),
            ex("ca-verb-010", "Esta es mi casa.", "Aquesta és {la meva casa|casa meva}."),
            ex("ca-verb-011", "La estación está cerca de aquí.", "L'estació és a prop d'aquí."),
            ex("ca-verb-012", "No es caro.", "No és car."),
            ex("ca-verb-013", "Hoy es lunes.", "Avui és dilluns."),
            ex("ca-verb-014", "¿Qué es esto?", "Què és això?"),
            ex("ca-verb-015", "La fiesta es en casa de Marta.", "La festa és a casa de{| la} Marta."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-02",
        title = "Haver: hi ha y haver de",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Haver** es uno de los verbos más frecuentes porque forma los tiempos del pasado. En presente lo usarás de dos maneras: **hi ha** (hay) y **haver de** (tener que).

            ## Presente
            | jo          he
            | tu          has
            | ell/ella    ha
            | nosaltres   hem
            | vosaltres   heu
            | ells/elles  han

            ## Hi ha: hay
            Como "hay", no cambia en plural:
            - **Hi ha** un problema. Hay un problema.
            - **Hi ha** molta gent. Hay mucha gente.
            - **No hi ha** cafè. No hay café.
            - **Quants** estudiants **hi ha**? ¿Cuántos estudiantes hay?
            - **No hi ha ningú.** No hay nadie.

            ## Haver de + infinitivo: tener que
            - **He de** treballar. Tengo que trabajar.
            - **Has d'**estudiar. Tienes que estudiar. (**de** pasa a **d'** delante de vocal)
            - **Què he de fer?** ¿Qué tengo que hacer?
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-016", "Hay un problema.", "Hi ha un problema."),
            ex("ca-verb-017", "Hay mucha gente.", "Hi ha molta gent."),
            ex("ca-verb-018", "¿Hay una panadería cerca de aquí?", "Hi ha {un forn|una fleca} a prop d'aquí?"),
            ex("ca-verb-019", "No hay café.", "No hi ha cafè."),
            ex("ca-verb-020", "¿Cuántos estudiantes hay?", "Quants estudiants hi ha?"),
            ex("ca-verb-021", "¿Qué hay en la televisión?", "Què hi ha a la {televisió|tele}?"),
            ex("ca-verb-022", "No hay nadie en casa.", "No hi ha ningú a casa."),
            ex("ca-verb-023", "En la habitación hay dos camas.", "A l'habitació hi ha dos llits.", "Hi ha dos llits a l'habitació."),
            ex("ca-verb-024", "Tengo que trabajar mañana.", "{|Jo }he de treballar demà.", "Demà {|jo }he de treballar."),
            ex("ca-verb-025", "Tienes que estudiar más.", "{|Tu }has d'estudiar més."),
            ex("ca-verb-026", "Ella tiene que ir al médico.", "{|Ella }ha d'anar al metge."),
            ex("ca-verb-027", "Tenemos que irnos ahora.", "{|Nosaltres }hem de marxar ara.", "Ara {|nosaltres }hem de marxar."),
            ex("ca-verb-028", "¿Tenéis que trabajar el sábado?", "{|Vosaltres }heu de treballar {|el }dissabte?"),
            ex("ca-verb-029", "Tienen que comprar pan.", "{|Ells |Elles }han de comprar pa."),
            ex("ca-verb-030", "¿Qué tengo que hacer?", "Què he de fer?"),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-03",
        title = "Estar: cómo y dónde",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Estar** dice cómo está alguien o algo ahora mismo, y dónde están las personas y las cosas.

            ## Presente
            | jo          estic
            | tu          estàs
            | ell/ella    està
            | nosaltres   estem
            | vosaltres   esteu
            | ells/elles  estan

            ## Cuándo se usa
            - Cómo estás: **Com estàs?** **Estic** bé. **Estic** cansat.
            - Un estado que puede cambiar: La botiga **està** tancada. La sopa **està** freda.
            - Dónde están las personas y las cosas: **Estem** a casa. Les claus **estan** a la taula. (Aquí también es correcto **ser**: **Som** a casa.)
            - Algo que pasa ahora, con el gerundio (**-ant**, **-ent**, **-int**): **Estic** treballant. **Què estàs fent?**

            ## Expresiones útiles
            - **estar a punt**: estar listo
            - **estar ocupat**: estar ocupado
            - **estar content**: estar contento
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-031", "¿Cómo estás?", "Com estàs{| tu}?"),
            ex("ca-verb-032", "Estoy muy bien, gracias.", "{|Jo }estic molt bé, gràcies."),
            ex("ca-verb-033", "Estoy cansado.", "{|Jo }estic {cansat|cansada}."),
            ex("ca-verb-034", "Ella está enferma.", "{|Ella }està malalta."),
            ex("ca-verb-035", "Estamos en casa.", "{|Nosaltres }{estem|som} a casa."),
            ex("ca-verb-036", "¿Dónde estáis?", "On {esteu|sou}{| vosaltres}?"),
            ex("ca-verb-037", "Las llaves están en la mesa.", "Les claus {estan|són} a la taula."),
            ex("ca-verb-038", "La tienda está cerrada.", "La botiga està tancada."),
            ex("ca-verb-039", "La sopa está fría.", "La sopa està freda."),
            ex("ca-verb-040", "Estoy trabajando.", "{|Jo }estic treballant."),
            ex("ca-verb-041", "¿Qué estás haciendo?", "Què estàs fent?", "Què fas?"),
            ex("ca-verb-042", "Están contentos.", "{|Ells }estan contents.", "{|Elles }estan contentes."),
            ex("ca-verb-043", "Los niños están durmiendo.", "Els nens estan dormint."),
            ex("ca-verb-044", "¿Estás listo?", "{|Tu }estàs {a punt|preparat|preparada}?"),
            ex("ca-verb-045", "El baño está ocupado.", "{El lavabo|El bany} està ocupat."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-04",
        title = "Tenir: tener",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Tenir** significa "tener": cosas, familia, tiempo, edad y muchas sensaciones, casi siempre como en español.

            ## Presente
            | jo          tinc
            | tu          tens
            | ell/ella    té
            | nosaltres   tenim
            | vosaltres   teniu
            | ells/elles  tenen
            **Té** lleva acento para distinguirlo de **te** (la bebida, o el pronombre).

            ## Cuándo se usa
            - Lo que tienes y tu familia: **Tinc** dos fills. **No tenen** cotxe.
            - La edad: **Té** quaranta anys. **Quants anys tens?**
            - Planes y tiempo: Avui **tinc** una reunió. **Teniu** temps?

            ## Sensaciones
            - **tenir gana** / **set**: tener hambre / sed (¡**gana** es hambre, no ganas!)
            - **tenir fred** / **calor**: tener frío / calor
            - **tenir son**: tener sueño
            - **tenir pressa**: tener prisa
            - **tenir raó**: tener razón
            - **tenir por (de)**: tener miedo (de)
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-046", "Tengo dos hijos.", "{|Jo }tinc dos fills."),
            ex("ca-verb-047", "¿Tienes un bolígrafo?", "{|Tu }tens un bolígraf?"),
            ex("ca-verb-048", "Él tiene cuarenta años.", "{|Ell }té quaranta anys."),
            ex("ca-verb-049", "Tenemos un perro y un gato.", "{|Nosaltres }tenim un gos i un gat."),
            ex("ca-verb-050", "¿Tenéis tiempo?", "{|Vosaltres }teniu temps?"),
            ex("ca-verb-051", "No tienen coche.", "{|Ells |Elles }no tenen cotxe."),
            ex("ca-verb-052", "Tengo hambre y sed.", "{|Jo }tinc gana i set."),
            ex("ca-verb-053", "¿Tienes frío?", "{|Tu }tens fred?"),
            ex("ca-verb-054", "Tengo prisa.", "{|Jo }tinc pressa."),
            ex("ca-verb-055", "Tienes razón.", "{|Tu }tens raó."),
            ex("ca-verb-056", "Ella tiene miedo de los perros.", "{|Ella }té por dels gossos."),
            ex("ca-verb-057", "Tengo sueño.", "{|Jo }tinc son."),
            ex("ca-verb-058", "El piso tiene terraza.", "El pis té {una terrassa|terrassa}."),
            ex("ca-verb-059", "Hoy tengo una reunión.", "Avui {|jo }tinc una reunió.", "{|Jo }tinc una reunió avui."),
            ex("ca-verb-060", "¿Cuántos años tienen tus hijos?", "Quants anys tenen els teus fills?"),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-05",
        title = "Fer: hacer",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Fer** significa "hacer", y como en español sirve también para hablar del tiempo y del tiempo transcurrido.

            ## Presente
            | jo          faig
            | tu          fas
            | ell/ella    fa
            | nosaltres   fem
            | vosaltres   feu
            | ells/elles  fan

            ## Hacer
            - **Què fas** el cap de setmana? ¿Qué haces el fin de semana?
            - **fer esport**: hacer deporte, **fer els deures**: hacer los deberes
            - **fer la compra**: hacer la compra, **fer el sopar**: hacer la cena
            - **fer una foto**: hacer una foto
            - **Què fa** el teu germà? ¿Qué hace tu hermano?

            ## El tiempo
            - **Quin temps fa?** ¿Qué tiempo hace?
            - **Fa sol.** Hace sol. **Fa vent.** Hace viento.
            - **Fa calor.** Hace calor. **Fa fred.** Hace frío.

            ## El tiempo transcurrido
            **Fa** + tiempo + **que** + presente, como "hace... que":
            - **Fa dos anys que visc aquí.** Hace dos años que vivo aquí.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-061", "¿Qué haces el fin de semana?", "Què fas el cap de setmana?"),
            ex("ca-verb-062", "Hago deporte cada día.", "{|Jo }faig esport cada dia."),
            ex("ca-verb-063", "Hoy hace sol.", "Avui fa sol."),
            ex("ca-verb-064", "Hace mucho frío.", "Fa molt{ de|} fred."),
            ex("ca-verb-065", "Hacemos la compra los sábados.", "{|Nosaltres }fem la compra {els dissabtes|el dissabte}."),
            ex("ca-verb-066", "Ella hace la cena.", "{|Ella }fa el sopar."),
            ex("ca-verb-067", "¿Qué hacéis esta noche?", "Què feu aquesta nit?"),
            ex("ca-verb-068", "Hacen un pastel.", "{|Ells |Elles }fan un pastís."),
            ex("ca-verb-069", "Hace dos años que vivo aquí.", "Fa dos anys que visc aquí."),
            ex("ca-verb-070", "Hace calor.", "Fa calor."),
            ex("ca-verb-071", "¿Qué tiempo hace?", "Quin temps fa?"),
            ex("ca-verb-072", "Hago los deberes.", "{|Jo }faig els deures."),
            ex("ca-verb-073", "¿Hacemos una foto?", "Fem una foto?"),
            ex("ca-verb-074", "¿Qué hace tu hermano?", "Què fa el teu germà?"),
            ex("ca-verb-075", "Hace viento.", "Fa vent."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-06",
        title = "Poder: poder",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Poder** + infinitivo significa "poder": ser capaz, tener permiso y pedir cosas con cortesía.

            ## Presente
            | jo          puc
            | tu          pots
            | ell/ella    pot
            | nosaltres   podem
            | vosaltres   podeu
            | ells/elles  poden

            ## Cuándo se usa
            - Permiso: **Puc** entrar? **Puc** pagar amb targeta?
            - Peticiones: **Em pots** ajudar? (tu) **Ho pot** repetir? (vostè)
            - Ser capaz: Avui **no puc** venir. **No pot** dormir.
            - Lo que está permitido, para cualquiera: Aquí **no es pot** fumar.
            - **No pot ser!** ¡No puede ser!

            ## ¿Poder o saber?
            Como en español, **saber** es para una habilidad aprendida: **Sap** nedar. Sabe nadar. **Poder** es para lo que es posible o está permitido: Avui **no pot** nedar. Hoy no puede nadar.

            ## Dónde van los pronombres
            El pronombre va delante de **poder** o detrás del infinitivo, unido con guion: **Em pots ajudar?** = **Pots ajudar-me?**
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-076", "¿Puedo entrar?", "Puc entrar?"),
            ex("ca-verb-077", "¿Me puedes ayudar?", "{|Tu }em pots ajudar?", "{|Tu }pots ajudar-me?"),
            ex("ca-verb-078", "¿Lo puede repetir, por favor?", "Ho pot repetir, si us plau?", "Pot repetir-ho, si us plau?"),
            ex("ca-verb-079", "Hoy no puedo venir.", "Avui {|jo }no puc venir.", "{|Jo }no puc venir avui."),
            ex("ca-verb-080", "Podemos ir en autobús.", "{|Nosaltres }podem anar {amb|en} autobús."),
            ex("ca-verb-081", "¿Podéis hablar más despacio?", "{|Vosaltres }podeu parlar més {a poc a poc|lentament}?"),
            ex("ca-verb-082", "No pueden aparcar aquí.", "{|Ells |Elles }no poden aparcar aquí."),
            ex("ca-verb-083", "Puedes sentarte aquí.", "{|Tu }pots {seure|asseure't} aquí."),
            ex("ca-verb-084", "¿Puedo pagar con tarjeta?", "Puc pagar amb targeta?"),
            ex("ca-verb-085", "Ella no puede dormir.", "{|Ella }no pot dormir."),
            ex("ca-verb-086", "¿Podemos abrir la ventana?", "{|Nosaltres }podem obrir la finestra?"),
            ex("ca-verb-087", "¿Dónde puedo comprar un billete?", "On puc comprar un bitllet?"),
            ex("ca-verb-088", "¡No puede ser!", "No pot ser!"),
            ex("ca-verb-089", "¿Me puede traer la cuenta, por favor?", "Em pot portar el compte, si us plau?", "Pot portar-me el compte, si us plau?"),
            ex("ca-verb-090", "Aquí no se puede fumar.", "Aquí no es pot fumar.", "No es pot fumar aquí."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-07",
        title = "Dir: decir",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Dir** significa "decir". Con **es** sirve para los nombres (**dir-se**, llamarse), y **voler dir** significa "querer decir".

            ## Presente
            | jo          dic
            | tu          dius
            | ell/ella    diu
            | nosaltres   diem
            | vosaltres   dieu
            | ells/elles  diuen

            ## Decir
            - **Què dius?** ¿Qué dices?
            - **Diu que** està cansat. Dice que está cansado.
            - **Diuen que** és molt car. Dicen que es muy caro.
            - **No dic res.** No digo nada.

            ## Nombres y palabras
            - **Em dic** Pau. Me llamo Pau. **Com es diu** el teu professor?
            - **Els meus amics em diuen** Pep. Mis amigos me llaman Pep.
            - **Com es diu** això en català? ¿Cómo se dice esto en catalán?
            - **Què vol dir** aquesta paraula? ¿Qué quiere decir esta palabra?

            ## Al teléfono
            Se contesta con **Digui?** (vostè) o **Digues?** (tu), como "¿Diga?".
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-091", "¿Qué dices?", "Què dius{| tu}?"),
            ex("ca-verb-092", "¿Cómo se dice esto en catalán?", "Com es diu això en català?"),
            ex("ca-verb-093", "Me llamo Pau.", "Em dic Pau."),
            ex("ca-verb-094", "¿Cómo se llama tu profesor?", "Com es diu el teu {professor|professora}?"),
            ex("ca-verb-095", "Ella siempre dice la verdad.", "{|Ella }sempre diu la veritat.", "{|Ella }diu sempre la veritat."),
            ex("ca-verb-096", "Digo hola a mis vecinos.", "{|Jo }dic hola als meus veïns."),
            ex("ca-verb-097", "Decimos \"bon profit\" antes de comer.", "{|Nosaltres }diem \"bon profit\" abans de menjar.", "Abans de menjar {|nosaltres }diem \"bon profit\"."),
            ex("ca-verb-098", "¿Qué decís?", "Què dieu{| vosaltres}?"),
            ex("ca-verb-099", "Dicen que es muy caro.", "Diuen que és molt car."),
            ex("ca-verb-100", "El cartel dice \"tancat\".", "El cartell diu \"tancat\"."),
            ex("ca-verb-101", "No digo nada.", "{|Jo }no dic res."),
            ex("ca-verb-102", "¿Diga? (al contestar el teléfono)", "Digui?", "Digues?"),
            ex("ca-verb-103", "¿Qué quiere decir esta palabra?", "Què vol dir aquesta paraula?"),
            ex("ca-verb-104", "Él dice que está cansado.", "{|Ell }diu que està cansat."),
            ex("ca-verb-105", "Mis amigos me llaman Pep.", "Els meus amics em diuen Pep."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-08",
        title = "Anar: ir",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Anar** significa "ir". También sirve para preguntar cómo van las cosas.

            ## Presente
            | jo          vaig
            | tu          vas
            | ell/ella    va
            | nosaltres   anem
            | vosaltres   aneu
            | ells/elles  van

            ## Ir a un sitio
            - **anar a** + lugar: **Vaig a** la platja. **Anem al** cine. (**al** = a + el)
            - **anar a casa**: ir a casa
            - **anar amb** (o **en**) autobús, bicicleta: ir en autobús, en bici
            - **anar a peu**: ir a pie
            - **Anem!** o **Som-hi!** ¡Vamos!

            ## Cómo van las cosas
            - **Com va?** ¿Cómo va?
            - **Tot va bé.** Todo va bien.

            ## Cuidado: vaig + infinitivo es pasado
            En español "voy a comer" es futuro, pero en catalán **vaig menjar** significa "comí". Para los planes, usa el presente: **Demà vaig al mercat.** Mañana voy al mercado.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-106", "Voy a trabajar en autobús.", "{|Jo }vaig a treballar {amb|en} autobús.", "{|Jo }vaig a la feina {amb|en} autobús."),
            ex("ca-verb-107", "¿Adónde vas?", "On vas{| tu}?", "Tu on vas?"),
            ex("ca-verb-108", "¿Cómo va?", "Com va?"),
            ex("ca-verb-109", "Ella va al gimnasio los lunes.", "{|Ella }va al gimnàs {els dilluns|el dilluns}."),
            ex("ca-verb-110", "Vamos a la playa.", "{|Nosaltres }anem a la platja."),
            ex("ca-verb-111", "¿Vais a la fiesta?", "{|Vosaltres }aneu a la festa?"),
            ex("ca-verb-112", "Van a la escuela a pie.", "{|Ells |Elles }van a l'escola a peu."),
            ex("ca-verb-113", "¡Vamos!", "Anem!", "Som-hi!"),
            ex("ca-verb-114", "¿Vamos al cine?", "Anem al {cine|cinema}?"),
            ex("ca-verb-115", "Voy al mercado los sábados.", "{|Jo }vaig al mercat {els dissabtes|el dissabte}."),
            ex("ca-verb-116", "Este autobús va al aeropuerto.", "Aquest autobús va a l'aeroport."),
            ex("ca-verb-117", "Todo va bien.", "Tot va bé."),
            ex("ca-verb-118", "Voy a casa.", "{|Jo }vaig a casa.", "Me'n vaig a casa."),
            ex("ca-verb-119", "Vamos en bici.", "{|Nosaltres }anem {amb|en} {bicicleta|bici}."),
            ex("ca-verb-120", "¿Cómo vas al trabajo?", "Com vas a {la feina|treballar}?"),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-09",
        title = "Veure: ver",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Veure** significa "ver", también una película o la televisión.

            ## Presente
            | jo          veig
            | tu          veus
            | ell/ella    veu
            | nosaltres   veiem
            | vosaltres   veieu
            | ells/elles  veuen

            ## Cuándo se usa
            - Ver: **Veus** aquell edifici? Des d'aquí **es veu** el mar.
            - Ver a alguien: **Veu** els seus avis els diumenges. (sin **a** delante de la persona)
            - Ver la tele o una película: **Veiem** una pel·lícula. **Veuen** molta televisió.
            - El aspecto de alguien: **Et veig** cansat. Te veo cansado.

            ## Hi veure: poder ver
            Con **hi**, veure significa tener vista: **No hi veig.** No veo. **No hi veu bé sense ulleres.** No ve bien sin gafas.

            ## Expresiones útiles
            - **Ens veiem!** ¡Nos vemos! **Ens veiem demà.** Nos vemos mañana.
            - **A veure...** A ver...

            ## ¿Veure o mirar?
            Como en español, **mirar** es mirar a propósito: **Mira!** ¡Mira! Para la televisión se usan los dos: **Què mires?** = **Què estàs veient?**
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-121", "No veo nada.", "{|Jo }no {|hi }veig res."),
            ex("ca-verb-122", "¿Ves aquel edificio?", "{|Tu }veus aquell edifici?"),
            ex("ca-verb-123", "¡Nos vemos mañana!", "Ens veiem demà!"),
            ex("ca-verb-124", "Vemos una película cada viernes.", "{|Nosaltres }veiem una pel·lícula {cada divendres|els divendres}."),
            ex("ca-verb-125", "Ella ve a sus abuelos los domingos.", "{|Ella }veu els seus avis {els diumenges|el diumenge}."),
            ex("ca-verb-126", "Desde aquí se ve el mar.", "Des d'aquí es veu el mar.", "Es veu el mar des d'aquí."),
            ex("ca-verb-127", "¿Veis el cartel?", "{|Vosaltres }veieu el cartell?"),
            ex("ca-verb-128", "Ven mucha televisión.", "{|Ells |Elles }veuen molta {televisió|tele}."),
            ex("ca-verb-129", "A ver...", "A veure..."),
            ex("ca-verb-130", "No veo mucho a mi hermano.", "{|Jo }no veig gaire el meu germà."),
            ex("ca-verb-131", "Nos vemos a las ocho.", "Ens veiem a les vuit."),
            ex("ca-verb-132", "Te veo cansado.", "Et veig {cansat|cansada}."),
            ex("ca-verb-133", "¿Qué estás viendo?", "Què {estàs veient|mires}?"),
            ex("ca-verb-134", "El jueves veo al médico.", "{Dijous|El dijous} {|jo }veig el metge."),
            ex("ca-verb-135", "Él no ve bien sin gafas.", "{|Ell }no {hi |}veu bé sense ulleres."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-10",
        title = "Donar: dar",
        level = "A1",
        category = REGULAR_AR,
        explanation = """
            **Donar** significa "dar". Es un verbo regular en **-ar** y aparece en algunas expresiones de cada día.

            ## Presente
            | jo          dono
            | tu          dones
            | ell/ella    dona
            | nosaltres   donem
            | vosaltres   doneu
            | ells/elles  donen
            Los libros antiguos escriben **dóna** para "da". Desde 2017 es **dona**, igual que el sustantivo "mujer".

            ## Dar a alguien
            Quien recibe lleva **a**, o un pronombre delante del verbo:
            - **Dono** flors **a** la meva mare. Le doy flores a mi madre.
            - **Em dones** l'aigua? ¿Me das el agua? (**em**: me, **et**: te, **ens**: nos)
            - El professor **ens dona** molts deures. El profesor nos pone muchos deberes.

            ## Expresiones
            - **Em dona igual.** Me da igual.
            - **donar les gràcies**: dar las gracias
            - **donar un cop de mà**: echar una mano
            - **donar feina**: dar trabajo
            - **La finestra dona al carrer.** La ventana da a la calle.

            ## El presente para el futuro cercano
            Como en español, el presente sirve para algo que pasará pronto: **Demà et dono les claus.** Mañana te doy las llaves.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-136", "Le doy flores a mi madre.", "{|Jo }dono flors a la meva mare."),
            ex("ca-verb-137", "¿Me das el agua, por favor?", "Em dones l'aigua, si us plau?", "Em passes l'aigua, si us plau?"),
            ex("ca-verb-138", "Ella da clases de catalán.", "{|Ella }{dona|dóna} classes de català."),
            ex("ca-verb-139", "Damos las gracias al profesor.", "{|Nosaltres }donem les gràcies {al professor|a la professora}."),
            ex("ca-verb-140", "Me da igual.", "Em {dona|dóna} igual."),
            ex("ca-verb-141", "¿Le dais de comer al gato?", "{|Vosaltres }doneu menjar al gat?"),
            ex("ca-verb-142", "Dan un mapa gratis en la oficina de turismo.", "Donen un mapa {gratuït|gratis} a l'oficina de turisme."),
            ex("ca-verb-143", "La ventana da a la calle.", "La finestra {dona|dóna} al carrer."),
            ex("ca-verb-144", "¿Me echas una mano?", "Em dones un cop de mà?"),
            ex("ca-verb-145", "El profesor nos pone muchos deberes.", "El professor ens {dona|dóna} molts deures."),
            ex("ca-verb-146", "Te doy mi número de teléfono.", "Et dono el meu {número de telèfon|telèfon}."),
            ex("ca-verb-147", "Los perros dan mucho trabajo.", "Els gossos donen molta feina."),
            ex("ca-verb-148", "El médico me da un medicamento.", "El metge em {dona|dóna} un medicament."),
            ex("ca-verb-149", "Mañana te doy las llaves.", "Demà et dono les claus.", "Et dono les claus demà."),
            ex("ca-verb-150", "Eso me da una idea.", "Això em {dona|dóna} una idea."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-11",
        title = "Saber: saber",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Saber** significa "saber": un dato, o una habilidad aprendida. Como en español, también significa "tener sabor".

            ## Presente
            | jo          sé
            | tu          saps
            | ell/ella    sap
            | nosaltres   sabem
            | vosaltres   sabeu
            | ells/elles  saben
            **Sé** lleva acento para distinguirlo del pronombre **se**.

            ## Cuándo se usa
            - Datos: **Saps** on és l'estació? **Sé que** viu aquí.
            - Habilidades, con infinitivo: **Sap** nedar. Sabe nadar. **Sé** conduir. Sé conducir.
            - **No ho sé.** No lo sé.
            - **No sé què** fer. No sé qué hacer.

            ## ¿Saber o conèixer?
            Como "conocer", **conèixer** (**conec**, **coneixes**, **coneix**...) es conocer a una persona o un lugar. Pero no lleva **a** delante de la persona: **Coneixes la Marta?** ¿Conoces a Marta?

            ## Expresiones
            - **Em sap greu.** Lo siento.
            - **Qui sap?** ¿Quién sabe?
            - **Això sap molt bé.** Esto sabe muy bien.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-151", "No lo sé.", "No ho sé."),
            ex("ca-verb-152", "¿Sabes dónde está la estación?", "{|Tu }saps on és l'estació?"),
            ex("ca-verb-153", "Ella sabe nadar.", "{|Ella }sap nedar."),
            ex("ca-verb-154", "No sabemos cómo se llama.", "{|Nosaltres }no sabem com es diu."),
            ex("ca-verb-155", "¿Sabéis cocinar?", "{|Vosaltres }sabeu cuinar?"),
            ex("ca-verb-156", "Saben hablar tres idiomas.", "{|Ells |Elles }saben parlar tres {llengües|idiomes}."),
            ex("ca-verb-157", "Sé que vive aquí.", "{|Jo }sé que viu aquí."),
            ex("ca-verb-158", "¿Sabe usted qué hora es?", "Sap quina hora és?"),
            ex("ca-verb-159", "Lo siento.", "Em sap greu."),
            ex("ca-verb-160", "Sé conducir.", "{|Jo }sé conduir."),
            ex("ca-verb-161", "¿Quién sabe?", "Qui sap?"),
            ex("ca-verb-162", "Mi hijo ya sabe leer.", "El meu fill ja sap llegir."),
            ex("ca-verb-163", "¿Conoces a Marta?", "{|Tu }coneixes{| la} Marta?"),
            ex("ca-verb-164", "No sé qué hacer.", "{|Jo }no sé què fer."),
            ex("ca-verb-165", "Esto sabe muy bien.", "Això sap molt bé."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-12",
        title = "Voler: querer",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Voler** significa "querer". Su forma de cortesía **voldria** significa "querría" o "me gustaría".

            ## Presente
            | jo          vull
            | tu          vols
            | ell/ella    vol
            | nosaltres   volem
            | vosaltres   voleu
            | ells/elles  volen

            ## Cuándo se usa
            - Con un sustantivo: **Vull** un cafè. La meva filla **vol** un gos.
            - Con un infinitivo: **Volem** aprendre català. **Què vols** fer avui?
            - Para ofrecer: **Vols** venir? **Vols** més pa? **Vol** beure alguna cosa? (vostè)

            ## Pedir con cortesía
            **Voldria** (querría) y **voldríem** (querríamos) son más corteses que **vull**:
            - **Voldria** un got d'aigua, si us plau.
            - **Voldríem** una taula per a dues persones.

            ## Expresiones
            - **voler dir**: querer decir. **Què vol dir** "bon profit"?
            - **Com vulguis.** Como quieras.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-166", "Quiero un café.", "{|Jo }vull un cafè."),
            ex("ca-verb-167", "¿Quieres venir?", "{|Tu }vols venir?"),
            ex("ca-verb-168", "¿Qué quiere ella?", "Què vol{| ella}?"),
            ex("ca-verb-169", "Queremos aprender catalán.", "{|Nosaltres }volem aprendre català."),
            ex("ca-verb-170", "¿Qué queréis comer?", "Què voleu menjar{| vosaltres}?"),
            ex("ca-verb-171", "Quieren vivir en Girona.", "{|Ells |Elles }volen viure a Girona."),
            ex("ca-verb-172", "Querría un vaso de agua, por favor.", "Voldria un got d'aigua, si us plau."),
            ex("ca-verb-173", "¿Quieres más pan?", "Vols més pa?"),
            ex("ca-verb-174", "No quiero ir allí.", "{|Jo }no {vull anar-hi|hi vull anar}."),
            ex("ca-verb-175", "¿Qué quiere decir \"bon profit\"?", "Què vol dir \"bon profit\"?"),
            ex("ca-verb-176", "¿Quiere usted beber algo?", "Vol beure alguna cosa?", "Vostè vol beure alguna cosa?"),
            ex("ca-verb-177", "Mi hija quiere un perro.", "La meva filla vol un gos."),
            ex("ca-verb-178", "Como quieras.", "Com vulguis.", "Com vols."),
            ex("ca-verb-179", "Querríamos una mesa para dos.", "Voldríem una taula per a {dues persones|dos}."),
            ex("ca-verb-180", "¿Qué quieres hacer hoy?", "Què vols fer avui?"),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-13",
        title = "Venir: venir",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Venir** significa "venir": moverse hacia donde está quien habla.

            ## Presente
            | jo          vinc
            | tu          vens
            | ell/ella    ve
            | nosaltres   venim
            | vosaltres   veniu
            | ells/elles  venen
            Los libros antiguos escriben **véns** y **vénen**. Desde 2017 son **vens** y **venen**.

            ## Cuándo se usa
            - Venir a un sitio: **Vinc** a classe amb bicicleta. **Veniu** a sopar?
            - Venir con alguien: **Vens** amb mi?
            - Venir de: **D'on vens?** **Venen de** l'estació.
            - **venir a veure** algú: venir a ver a alguien

            ## ¿Venir o anar?
            **Venir** es ir hacia donde está quien habla. Para ir hacia donde está la persona con la que hablas se usa **anar**, como en español:
            - **Vine a casa meva!** ¡Ven a mi casa!
            - **—Joan, vine! —Ja vaig!** —¡Joan, ven! —¡Ya voy!
            - **Demà vaig a casa teva.** Mañana voy a tu casa.

            ## La semana que viene
            **Que ve** significa "que viene": **la setmana que ve**, **el mes que ve**, **l'any que ve**.

            ## Órdenes
            **Vine!** ¡Ven! (tu) **Vingui!** ¡Venga! (vostè)
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-181", "Vengo a clase en bici.", "{|Jo }vinc a classe {amb|en} {bicicleta|bici}."),
            ex("ca-verb-182", "¿Vienes conmigo?", "{|Tu }{vens|véns} amb mi?"),
            ex("ca-verb-183", "Ya viene el autobús.", "Ja ve l'autobús.", "L'autobús ja ve."),
            ex("ca-verb-184", "Venimos cada martes.", "{|Nosaltres }venim {cada dimarts|els dimarts}."),
            ex("ca-verb-185", "¿Venís a cenar esta noche?", "{|Vosaltres }veniu a sopar {aquesta nit|aquest vespre}?"),
            ex("ca-verb-186", "Vienen de la estación.", "{|Ells |Elles }{venen|vénen} de l'estació."),
            ex("ca-verb-187", "El mes que viene empiezo un trabajo nuevo.", "El mes que ve començo una feina nova.", "Començo una feina nova el mes que ve."),
            ex("ca-verb-188", "La semana que viene tenemos un examen.", "La setmana que ve tenim un examen.", "Tenim un examen la setmana que ve."),
            ex("ca-verb-189", "¿De dónde viene esta palabra?", "D'on ve aquesta paraula?"),
            ex("ca-verb-190", "¡Ven aquí!", "Vine aquí!", "Vine cap aquí!"),
            ex("ca-verb-191", "¿Vienes a mi casa el sábado?", "{|Tu }{vens|véns} a casa meva {|el }dissabte?", "{|El }dissabte {vens|véns} a casa meva?"),
            ex("ca-verb-192", "Mis padres vienen a verme.", "Els meus pares {venen|vénen} a {veure'm|visitar-me}."),
            ex("ca-verb-193", "¿Puedes venir mañana?", "Pots venir demà?", "Demà pots venir?"),
            ex("ca-verb-194", "Hoy ella no viene a clase.", "Avui {|ella }no ve a classe.", "{|Ella }no ve a classe avui."),
            ex("ca-verb-195", "¿De dónde vienes?", "D'on {vens|véns}?"),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-14",
        title = "Posar: poner",
        level = "A1",
        category = REGULAR_AR,
        explanation = """
            **Posar** significa "poner". Con **em**, **et**, **es**... significa ponerse algo, o ponerse de una manera.

            ## Presente
            | jo          poso
            | tu          poses
            | ell/ella    posa
            | nosaltres   posem
            | vosaltres   poseu
            | ells/elles  posen

            ## Poner cosas
            - **Poso** la llet a la nevera. Pongo la leche en la nevera.
            - **posar la taula** o **parar la taula**: poner la mesa
            - **posar música**, **posar la tele**: poner música, poner la tele

            ## En el bar
            - **Què li poso?** ¿Qué le pongo? (vostè)
            - **Em posa** un cafè, si us plau? ¿Me pone un café, por favor?

            ## Posar-se: ponerse
            | jo          em poso
            | tu          et poses
            | ell/ella    es posa
            | nosaltres   ens posem
            | vosaltres   us poseu
            | ells/elles  es posen
            - Ponerse ropa o crema: **Em poso** l'abric. **Es posa** les sabates.
            - Ponerse de una manera: **Es posa** nerviosa. Se pone nerviosa.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-196", "Pongo la leche en la nevera.", "{|Jo }poso la llet a la nevera."),
            ex("ca-verb-197", "¿Dónde pones las llaves?", "On poses les claus?"),
            ex("ca-verb-198", "Ella pone azúcar en el café.", "{|Ella }posa sucre al cafè."),
            ex("ca-verb-199", "Ponemos la mesa.", "{|Nosaltres }{posem|parem} la taula."),
            ex("ca-verb-200", "¿Ponemos música?", "Posem música?"),
            ex("ca-verb-201", "Ponen las bolsas en el coche.", "{|Ells |Elles }posen les bosses al cotxe."),
            ex("ca-verb-202", "Me pongo el abrigo.", "{|Jo }em poso l'abric."),
            ex("ca-verb-203", "Ella se pone nerviosa antes de los exámenes.", "{|Ella }es posa nerviosa abans dels exàmens."),
            ex("ca-verb-204", "Pon la tele.", "Posa la {tele|televisió}."),
            ex("ca-verb-205", "¿Qué le pongo? (en un bar)", "Què li poso?"),
            ex("ca-verb-206", "¿Me pone un café, por favor? (en un bar)", "Em posa un cafè, si us plau?"),
            ex("ca-verb-207", "Mi hijo se pone los zapatos.", "El meu fill es posa les sabates."),
            ex("ca-verb-208", "Pongo mi nombre en el formulario.", "{|Jo }poso el meu nom al formulari."),
            ex("ca-verb-209", "¿Ponéis los platos aquí?", "{|Vosaltres }poseu els plats aquí?"),
            ex("ca-verb-210", "Nos ponemos crema solar.", "{|Nosaltres }ens posem crema solar."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-15",
        title = "Passar: pasar",
        level = "A1",
        category = REGULAR_AR,
        explanation = """
            **Passar** tiene varios significados de cada día, casi todos como "pasar" en español: pasar por un sitio, pasar el tiempo y ocurrir.

            ## Presente
            | jo          passo
            | tu          passes
            | ell/ella    passa
            | nosaltres   passem
            | vosaltres   passeu
            | ells/elles  passen

            ## Ocurrir
            - **Què passa?** ¿Qué pasa?
            - **Què et passa?** ¿Qué te pasa? (tu)
            - **No passa res.** No pasa nada.
            - **Què passa si** arribo tard? ¿Qué pasa si llego tarde?

            ## Pasar el tiempo
            - **Passo** l'estiu al Pirineu. Paso el verano en el Pirineo.
            - **Passa** el dia treballant. Pasa el día trabajando.
            - **passar-ho bé**: pasarlo bien. **Passa-ho bé!** ¡Pásalo bien!

            ## Pasar por un sitio
            - El tren **passa per** Girona. El tren pasa por Girona.
            - **Em passes** la sal? ¿Me pasas la sal?
            - **Passi!** ¡Pase! (vostè)
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-211", "¿Qué pasa?", "Què passa?"),
            ex("ca-verb-212", "¿Qué te pasa?", "Què et passa?"),
            ex("ca-verb-213", "No pasa nada.", "No passa res."),
            ex("ca-verb-214", "Paso el verano en el Pirineo.", "{|Jo }passo l'estiu {al Pirineu|als Pirineus}."),
            ex("ca-verb-215", "¡Pásalo bien!", "Passa-ho bé!"),
            ex("ca-verb-216", "Nos lo pasamos muy bien.", "{|Nosaltres }ens ho passem molt bé."),
            ex("ca-verb-217", "El autobús pasa por delante de mi casa.", "L'autobús passa per davant de {casa meva|la meva casa}."),
            ex("ca-verb-218", "¿Pasáis la Navidad con la familia?", "{|Vosaltres }passeu el Nadal amb {la família|la vostra família}?"),
            ex("ca-verb-219", "El tiempo pasa muy deprisa.", "El temps passa molt {de pressa|ràpid}."),
            ex("ca-verb-220", "Pasan mucho tiempo en casa.", "{|Ells |Elles }passen molt de temps a casa."),
            ex("ca-verb-221", "¿Me pasas la sal?", "Em passes la sal?"),
            ex("ca-verb-222", "¿Qué pasa si llego tarde?", "Què passa si arribo tard?"),
            ex("ca-verb-223", "¡Pase! (usted)", "Passi!", "Passi, passi!", "Endavant!"),
            ex("ca-verb-224", "El tren pasa por Girona.", "El tren passa per Girona."),
            ex("ca-verb-225", "Ella pasa el día trabajando.", "{|Ella }passa el dia treballant."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-16",
        title = "Sortir: salir",
        level = "A1",
        category = IRREGULAR,
        explanation = """
            **Sortir** significa "salir". Los trenes y los autobuses **surten**, y el sol también.

            ## Presente
            | jo          surto
            | tu          surts
            | ell/ella    surt
            | nosaltres   sortim
            | vosaltres   sortiu
            | ells/elles  surten
            La **o** pasa a **u** cuando es tónica: **surto**, pero **sortim**.

            ## Cuándo se usa
            - Salir de un sitio: **sortir de** casa, de la feina, de l'escola
            - Salir a divertirse: **Surts** aquesta nit? **Sortim** a sopar.
            - Salir un transporte: El tren **surt** a les deu. **Quan surt** el pròxim autobús?
            - El sol: El sol **surt** a les set.
            - Salir con alguien: **Surt amb** en Pere. Sale con Pere.

            ## La salida
            **la sortida**: la salida. **On és la sortida?**
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-226", "Salgo de casa a las ocho.", "{|Jo }surto de casa a les vuit."),
            ex("ca-verb-227", "¿Sales esta noche?", "{|Tu }surts {aquesta nit|aquest vespre}?"),
            ex("ca-verb-228", "El tren sale a las diez.", "El tren surt a les deu."),
            ex("ca-verb-229", "Salimos los viernes.", "{|Nosaltres }sortim {els divendres|el divendres}."),
            ex("ca-verb-230", "¿A qué hora salís del trabajo?", "A quina hora sortiu de {la feina|treballar}?"),
            ex("ca-verb-231", "Salen a cenar.", "{|Ells |Elles }surten a sopar."),
            ex("ca-verb-232", "¿Dónde está la salida?", "On és la sortida?"),
            ex("ca-verb-233", "El sol sale a las siete.", "El sol surt a les set."),
            ex("ca-verb-234", "Ella sale con Pere.", "{|Ella }surt amb{| en} Pere."),
            ex("ca-verb-235", "No salgo mucho.", "{|Jo }no surto gaire."),
            ex("ca-verb-236", "¿Cuándo sale el próximo autobús?", "Quan surt el {pròxim|proper|següent} autobús?"),
            ex("ca-verb-237", "Mi hijo sale de la escuela a las cinco.", "El meu fill surt de l'escola a les cinc."),
            ex("ca-verb-238", "¿Por qué no sales con nosotros?", "Per què no surts amb nosaltres?"),
            ex("ca-verb-239", "El avión sale de Barcelona.", "L'avió surt de Barcelona."),
            ex("ca-verb-240", "¿Salimos a pasear?", "Sortim a passejar?"),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-17",
        title = "Quedar: quedar y quedarse",
        level = "A1",
        category = REGULAR_AR,
        explanation = """
            **Quedar** se usa casi como "quedar" en español: para citarse, para lo que sobra, para dónde está algo y para cómo sienta la ropa. **Quedar-se** significa "quedarse".

            ## Presente
            | jo          quedo
            | tu          quedes
            | ell/ella    queda
            | nosaltres   quedem
            | vosaltres   quedeu
            | ells/elles  queden

            ## Citarse
            - **Quedem** a les sis? ¿Quedamos a las seis?
            - **On quedem?** ¿Dónde quedamos?
            - **quedar amb** algú: quedar con alguien. Avui **quedo amb** l'Anna.

            ## Lo que queda
            - **No queda** llet. No queda leche.
            - **Queden** dos dies. Quedan dos días.

            ## Dónde está, y cómo sienta
            - **On queda** Correus? ¿Dónde queda Correos?
            - **Et queda bé.** Te queda bien. Les sabates **em queden** petites. Los zapatos me quedan pequeños.

            ## Quedar-se: quedarse
            | jo          em quedo
            | tu          et quedes
            | ell/ella    es queda
            | nosaltres   ens quedem
            | vosaltres   us quedeu
            | ells/elles  es queden
            - Avui **em quedo** a casa. Hoy me quedo en casa.
            - **Me'l quedo.** Me lo quedo (en una tienda).
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-241", "¿Quedamos a las seis?", "Quedem a les sis?"),
            ex("ca-verb-242", "Hoy quedo con Anna.", "Avui {|jo }quedo amb {l'Anna|Anna}.", "{|Jo }quedo amb {l'Anna|Anna} avui."),
            ex("ca-verb-243", "¿Dónde quedamos?", "On quedem?"),
            ex("ca-verb-244", "No queda leche.", "No queda llet."),
            ex("ca-verb-245", "Quedan dos días.", "Queden dos dies."),
            ex("ca-verb-246", "Esta camisa te queda bien.", "Aquesta camisa et queda {bé|molt bé}."),
            ex("ca-verb-247", "¿Dónde queda Correos?", "On queda {Correus|l'oficina de Correus}?"),
            ex("ca-verb-248", "Hoy me quedo en casa.", "Avui em quedo a casa.", "Em quedo a casa avui."),
            ex("ca-verb-249", "¿Os quedáis a cenar?", "{|Vosaltres }us quedeu a sopar?"),
            ex("ca-verb-250", "Se quedan en un hotel.", "{|Ells |Elles }es queden {en|a} un hotel."),
            ex("ca-verb-251", "¿Cuánto queda?", "Quant {en |}queda?"),
            ex("ca-verb-252", "Los zapatos me quedan pequeños.", "Les sabates em queden petites."),
            ex("ca-verb-253", "El sábado quedamos con unos amigos.", "{Dissabte|El dissabte} quedem amb uns amics.", "Quedem amb uns amics {|el }dissabte."),
            ex("ca-verb-254", "¿Quieres quedar mañana?", "Vols quedar demà?", "Demà vols quedar?"),
            ex("ca-verb-255", "Me lo quedo. (en una tienda)", "Me'l quedo."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-18",
        title = "Parlar: hablar",
        level = "A1",
        category = REGULAR_AR,
        explanation = """
            **Parlar** significa "hablar". Es el modelo de los verbos regulares en **-ar**, el grupo más grande.

            ## Presente
            | jo          parlo
            | tu          parles
            | ell/ella    parla
            | nosaltres   parlem
            | vosaltres   parleu
            | ells/elles  parlen
            Todos los verbos regulares en **-ar** funcionan igual: **treballar** → treballo, treballes, treballa...

            ## Las lenguas
            Sin artículo detrás de **parlar**: **Parlo** català. **Parles** anglès?
            - **una mica de**: un poco de. **Parlo una mica de català.**
            - **Parli més a poc a poc, si us plau.** Hable más despacio, por favor. (vostè)

            ## Hablar con y de
            - **parlar amb** algú: hablar con alguien. **Parlo amb** la meva mare cada dia.
            - **parlar de** alguna cosa: hablar de algo. **De què parleu?**
            - **parlar per telèfon**: hablar por teléfono

            ## Al teléfono
            - **Amb qui parlo?** ¿Con quién hablo?
            - **Puc parlar amb** el senyor Puig? ¿Puedo hablar con el señor Puig?
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-256", "Hablo un poco de catalán.", "{|Jo }parlo {una mica|un poc} de català."),
            ex("ca-verb-257", "¿Hablas inglés?", "{|Tu }parles anglès?"),
            ex("ca-verb-258", "Ella habla muy deprisa.", "{|Ella }parla molt {de pressa|ràpid}."),
            ex("ca-verb-259", "Hablamos catalán en casa.", "{|Nosaltres }parlem català a casa.", "A casa {|nosaltres }parlem català."),
            ex("ca-verb-260", "¿Habláis francés?", "{|Vosaltres }parleu francès?"),
            ex("ca-verb-261", "Hablan de fútbol.", "{|Ells |Elles }parlen de futbol."),
            ex("ca-verb-262", "¿Con quién hablo?", "Amb qui parlo?"),
            ex("ca-verb-263", "¿Puedo hablar con el señor Puig?", "Puc parlar amb el senyor Puig?"),
            ex("ca-verb-264", "Hable más despacio, por favor.", "Parli més {a poc a poc|lentament}, si us plau."),
            ex("ca-verb-265", "Hablo con mi madre cada día.", "{|Jo }parlo amb la meva mare cada dia."),
            ex("ca-verb-266", "¿De qué habláis?", "De què parleu?"),
            ex("ca-verb-267", "Mi hijo habla tres idiomas.", "El meu fill parla tres {llengües|idiomes}."),
            ex("ca-verb-268", "¿Habla usted catalán?", "Parla català?", "Vostè parla català?"),
            ex("ca-verb-269", "No hablo alemán.", "{|Jo }no parlo alemany."),
            ex("ca-verb-270", "Hablamos por teléfono.", "{|Nosaltres }parlem per telèfon."),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-19",
        title = "Portar: llevar y traer",
        level = "A1",
        category = REGULAR_AR,
        explanation = """
            **Portar** significa "llevar" y "traer": un objeto, a alguien a un sitio, o la ropa que llevas puesta.

            ## Presente
            | jo          porto
            | tu          portes
            | ell/ella    porta
            | nosaltres   portem
            | vosaltres   porteu
            | ells/elles  porten

            ## Cuándo se usa
            - Traer: **Porto** el vi. **Porto alguna cosa?** ¿Traigo algo?
            - Llevar encima: **Sempre porto** el mòbil. **No porto** diners.
            - Llevar a alguien: **Portem** els nens a l'escola.
            - Llevar ropa o gafas: **Porta** ulleres. **Porta** una jaqueta blava.
            - Cuánto tiempo: **Porto** dos anys vivint aquí. Llevo dos años viviendo aquí.

            ## En el restaurante
            **Em porta el compte, si us plau?** ¿Me trae la cuenta, por favor? (vostè)
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-271", "Traigo el vino.", "{|Jo }porto el vi."),
            ex("ca-verb-272", "¿Qué traes?", "Què portes{| tu}?"),
            ex("ca-verb-273", "Ella lleva gafas.", "{|Ella }porta ulleres."),
            ex("ca-verb-274", "Llevamos a los niños a la escuela.", "{|Nosaltres }portem {els nens|els fills} a l'escola."),
            ex("ca-verb-275", "¿Lleváis paraguas?", "{|Vosaltres }porteu {|un }paraigua?"),
            ex("ca-verb-276", "Llevan uniforme.", "{|Ells |Elles }porten uniforme."),
            ex("ca-verb-277", "Llevo dos años viviendo aquí.", "{|Jo }porto dos anys vivint aquí.", "Fa dos anys que visc aquí."),
            ex("ca-verb-278", "¿Me trae la cuenta, por favor?", "Em porta el compte, si us plau?"),
            ex("ca-verb-279", "Este autobús te lleva a la playa.", "Aquest autobús et porta a la platja."),
            ex("ca-verb-280", "Él lleva una chaqueta azul.", "{|Ell }porta una jaqueta blava."),
            ex("ca-verb-281", "Siempre llevo el móvil.", "{|Jo }sempre porto el mòbil.", "{|Jo }porto sempre el mòbil."),
            ex("ca-verb-282", "¿Traigo algo?", "Porto alguna cosa?"),
            ex("ca-verb-283", "Mi marido me lleva al aeropuerto.", "El meu marit em porta a l'aeroport."),
            ex("ca-verb-284", "No llevo dinero.", "{|Jo }no porto {diners|efectiu}."),
            ex("ca-verb-285", "¿Puedo traer a un amigo?", "Puc portar {un amic|una amiga}?"),
        ),
    ),
    Lesson(
        id = "ca-verb-lesson-20",
        title = "Trobar: encontrar",
        level = "A1",
        category = REGULAR_AR,
        explanation = """
            **Trobar** significa "encontrar", y también "parecer" o "creer" al dar una opinión. **Trobar-se** significa "encontrarse": quedar con alguien o sentirse.

            ## Presente
            | jo          trobo
            | tu          trobes
            | ell/ella    troba
            | nosaltres   trobem
            | vosaltres   trobeu
            | ells/elles  troben

            ## Encontrar
            - **No trobo** les claus. No encuentro las llaves.
            - **On puc trobar** una farmàcia? ¿Dónde puedo encontrar una farmacia?

            ## Dar una opinión
            - **Trobo que** és una bona idea. Creo que es una buena idea.
            - **Com trobes** el pis? ¿Qué te parece el piso?
            - **Troben** el pis molt petit. Encuentran el piso muy pequeño.

            ## Trobar-se
            - Quedar: **Ens trobem** a l'estació. Nos encontramos en la estación.
            - Sentirse: **Com es troba?** ¿Cómo se encuentra? (vostè) **No em trobo bé.** No me encuentro bien.
            - Estar en un sitio (formal): **On es troba** el museu?

            ## Trobar a faltar: echar de menos
            **Trobo a faltar** la meva família. Echo de menos a mi familia.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-verb-286", "No encuentro las llaves.", "{|Jo }no trobo {les claus|les meves claus}."),
            ex("ca-verb-287", "¿Crees que es caro?", "{|Tu }trobes que és car?"),
            ex("ca-verb-288", "Creo que es una buena idea.", "{|Jo }trobo que és una bona idea.", "{|Jo }crec que és una bona idea."),
            ex("ca-verb-289", "Ella no encuentra trabajo.", "{|Ella }no troba feina."),
            ex("ca-verb-290", "Nos encontramos en la estación.", "{|Nosaltres }ens trobem a l'estació."),
            ex("ca-verb-291", "¿Cómo se encuentra usted?", "Com es troba{| vostè}?"),
            ex("ca-verb-292", "No me encuentro bien.", "{|Jo }no em trobo bé."),
            ex("ca-verb-293", "¿Dónde se encuentra el museo?", "On es troba el museu?", "On és el museu?"),
            ex("ca-verb-294", "Echo de menos a mi familia.", "{|Jo }trobo a faltar la meva família."),
            ex("ca-verb-295", "¿Echáis de menos Londres?", "{|Vosaltres }trobeu a faltar Londres?"),
            ex("ca-verb-296", "Encuentran el piso muy pequeño.", "{|Ells |Elles }troben el pis molt petit."),
            ex("ca-verb-297", "¿Dónde puedo encontrar una farmacia?", "On puc trobar una farmàcia?"),
            ex("ca-verb-298", "Encuentro el catalán fácil.", "{|Jo }trobo el català fàcil.", "{|Jo }trobo que el català és fàcil."),
            ex("ca-verb-299", "¿Nos encontramos mañana?", "Ens trobem demà?", "Demà ens trobem?"),
            ex("ca-verb-300", "¿Qué te parece el piso?", "Com trobes el pis?"),
        ),
    ),
)
