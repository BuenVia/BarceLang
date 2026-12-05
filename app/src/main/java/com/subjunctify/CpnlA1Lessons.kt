package com.subjunctify

// The content of the CPNL A1 course: one lesson per unit of the CPNL's A1 course "ARA. Català per
// començar", each explanation ending with the unit's task. It's ported from the sibling web project
// (../catalan/src/lessons/ara), keeping its lesson and sentence IDs and its Catalan answers, with the
// prompts and notes in Spanish from Spain. It uses the post-2017 spelling ("soc"), accepting "sóc"
// too. See Exercise for the `{a|b}` answer syntax, and Explanation in MainActivity for the markup
// used in the notes.

private fun ex(id: String, spanish: String, pattern: String, vararg alsoAccepted: String) =
    Exercise(id, spanish, pattern, *alsoAccepted)

val cpnlA1Lessons: List<Lesson> = listOf(
    Lesson(
        id = "ca-ara-lesson-01",
        title = "Qui soc? ¿Quién soy?",
        level = "A1",
        category = "Presentarse",
        explanation = """
            Saluda y preséntate: tu nombre, de dónde eres, dónde vives, a qué te dedicas y qué lenguas hablas.

            ## Saludos
            - **Hola**: hola
            - **Bon dia**: buenos días
            - **Bona tarda**: buenas tardes
            - **Bona nit**: buenas noches
            - **Adéu**: adiós
            - **Fins aviat** / **Fins demà**: hasta pronto / hasta mañana
            - **Encantat** / **Encantada** o **Molt de gust**: encantado / encantada, mucho gusto
            - **Com estàs?** **Molt bé, gràcies. I tu?** ¿Cómo estás? Muy bien, gracias. ¿Y tú?

            ## Ser
            | jo          soc
            | tu          ets
            | ell/ella    és
            | nosaltres   som
            | vosaltres   sou
            | ells/elles  són
            Desde la reforma ortográfica de 2017, **soc** se escribe sin acento. Los libros más antiguos escriben **sóc**, y aquí también se acepta.

            ## Dir-se (llamarse) y viure (vivir)
            |             dir-se      viure
            | jo          em dic      visc
            | tu          et dius     vius
            | ell/ella    es diu      viu
            | nosaltres   ens diem    vivim
            | vosaltres   us dieu     viviu
            | ells/elles  es diuen    viuen

            ## Tu y vostè
            **Tu** es informal. **Vostè** es el "usted" de cortesía y, como en español, lleva el verbo en la forma de ell/ella:
            - **Com et dius?** ¿Cómo te llamas? (tu)
            - **Com es diu?** ¿Cómo se llama? (vostè)

            ## Presentarse
            - **Com et dius?** **Em dic** Anna.
            - **D'on ets?** **Soc de** Manchester.
            - **On vius?** **Visc a** Barcelona.
            - **A què et dediques?** **Soc** infermera.
            - **Quines llengües parles?** **Parlo** anglès i una mica de català.
            - **Quants anys tens?** **Tinc** trenta-dos anys.

            ## Nacionalidades y profesiones
            La mayoría añade **-a** en femenino. **-ès** pasa a **-esa**, y una vocal final tónica añade **-na**:
            |               masc.        fem.
            | inglés        anglès       anglesa
            | francés       francès      francesa
            | chino         xinès        xinesa
            | italiano      italià       italiana
            | marroquí      marroquí     marroquina
            | alemán        alemany      alemanya
            | profesor      professor    professora
            | enfermero     infermer     infermera
            Como en español, no hay artículo delante de la profesión: **Soc metge.** Soy médico.

            ## Presentar a otra persona
            Delante de un nombre, el catalán suele usar **en** (hombres) o **la** (mujeres): **Aquest és el meu amic en Jordi.** **Aquesta és la Marta.**

            ## Tarea: saluda y preséntate
            Bon dia! Em dic Anna. Soc anglesa, de Manchester, i visc a Barcelona. Soc infermera. Parlo anglès i una mica de català. Encantada!
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-001", "Buenos días, me llamo Anna.", "Bon dia, em dic Anna."),
            ex("ca-ara-002", "¿Cómo te llamas?", "Com et dius{| tu}?", "Tu com et dius?"),
            ex("ca-ara-003", "¿Cómo se llama usted?", "Com es diu{| vostè}?", "Vostè com es diu?"),
            ex("ca-ara-004", "Soy de Manchester.", "{|Jo }{soc|sóc} de Manchester."),
            ex("ca-ara-005", "¿De dónde eres?", "D'on ets{| tu}?", "Tu d'on ets?"),
            ex("ca-ara-006", "Ella es marroquí y él es chino.", "Ella és marroquina i ell és xinès."),
            ex("ca-ara-007", "Vivo en Barcelona.", "{|Jo }visc a Barcelona."),
            ex("ca-ara-008", "¿Dónde vives?", "On vius{| tu}?", "Tu on vius?"),
            ex("ca-ara-009", "Soy enfermera.", "{|Jo }{soc|sóc} {infermera|infermer}."),
            ex("ca-ara-010", "¿A qué te dedicas?", "{A què et dediques|De què treballes}?"),
            ex("ca-ara-011", "Hablo inglés y un poco de catalán.", "{|Jo }parlo anglès i una mica de català."),
            ex("ca-ara-012", "Tengo treinta y dos años.", "{|Jo }tinc trenta-dos anys."),
            ex("ca-ara-013", "Este es mi amigo Jordi.", "Aquest és el meu amic{| en} Jordi."),
            ex("ca-ara-014", "Mucho gusto.", "{Encantat|Encantada|Molt de gust}."),
            ex("ca-ara-015", "¡Adiós, hasta mañana!", "Adéu, fins demà!", "Fins demà, adéu!"),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-02",
        title = "La casa. El hogar",
        level = "A1",
        category = "La vivienda",
        explanation = """
            Describe una vivienda por dentro y di quién vive en ella.

            ## Tipos de vivienda
            - **el pis**: piso
            - **la casa**: casa
            - **l'àtic**: ático
            - **la planta** o **el pis**: planta, piso. **Visc al tercer pis.** Vivo en el tercer piso.

            ## Habitaciones
            - **el rebedor**: recibidor
            - **el passadís**: pasillo
            - **la sala d'estar**: sala de estar, salón
            - **el menjador**: comedor
            - **la cuina**: cocina
            - **l'habitació**: habitación, dormitorio
            - **el bany** o **el lavabo**: baño
            - **el balcó**, **la terrassa**: balcón, terraza

            ## Muebles y electrodomésticos
            - **el llit**: cama, **l'armari**: armario
            - **la taula**: mesa, **la cadira**: silla, **el sofà**: sofá
            - **la nevera**: nevera, **la rentadora**: lavadora
            - **la dutxa**: ducha, **la banyera**: bañera
            - **la finestra**: ventana, **la porta**: puerta

            ## Describirla
            **Tenir** dice lo que tiene una vivienda, y **hi ha**, lo que hay en ella:
            - **El pis té** tres habitacions. El piso tiene tres habitaciones.
            - **A la cuina hi ha** una taula. En la cocina hay una mesa.
            |               masc.        fem.
            | grande        gran         gran
            | pequeño       petit        petita
            | luminoso      lluminós     lluminosa
            | nuevo         nou          nova
            | viejo         vell         vella
            | barato        barat        barata
            | caro          car          cara

            ## Dónde está en la casa
            - **a la dreta** / **a l'esquerra**: a la derecha / a la izquierda
            - **al fons (de)**: al fondo (de)
            - **al costat de**: al lado de
            - **al** = a + el, **del** = de + el, **dels** = de + els

            ## Quién vive allí
            **El meu**, **la meva**, **els meus**, **les meves** significan "mi" y "mis". A diferencia del español, llevan artículo:
            - **Visc amb el meu marit.** Vivo con mi marido.
            - **Visc amb la meva dona i els meus fills.** Vivo con mi mujer y mis hijos.
            - **Visc sol** / **sola.** Vivo solo / sola.
            - **el company** / **la companya de pis**: compañero / compañera de piso

            ## Tarea: describe una vivienda por dentro y di quién vive en ella
            Visc en un pis amb el meu marit i els meus fills. El pis té tres habitacions i dos banys. La cuina és petita però molt lluminosa.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-016", "Vivo en un piso con mi marido.", "{|Jo }visc {en|a} un pis amb el meu marit."),
            ex("ca-ara-017", "El piso tiene tres habitaciones.", "El pis té tres habitacions."),
            ex("ca-ara-018", "La cocina es pequeña pero muy luminosa.", "La cuina és petita però molt lluminosa."),
            ex("ca-ara-019", "Hay dos baños.", "Hi ha dos {banys|lavabos}."),
            ex("ca-ara-020", "En la sala de estar hay un sofá grande.", "A la sala d'estar hi ha un sofà gran.", "Hi ha un sofà gran a la sala d'estar."),
            ex("ca-ara-021", "Mi habitación está al fondo del pasillo.", "La meva habitació és al fons del passadís."),
            ex("ca-ara-022", "El baño está a la derecha.", "{El bany|El lavabo} és a {la dreta|mà dreta}."),
            ex("ca-ara-023", "¿Hay balcón?", "Hi ha {|un }balcó?"),
            ex("ca-ara-024", "No hay lavadora.", "No hi ha {|cap }rentadora."),
            ex("ca-ara-025", "¿Quién vive contigo?", "Qui viu amb tu?"),
            ex("ca-ara-026", "Vivo solo.", "{|Jo }visc {sol|sola}."),
            ex("ca-ara-027", "La habitación de mis hijos es muy grande.", "L'habitació dels meus fills és molt gran."),
            ex("ca-ara-028", "Vivimos en el tercer piso.", "{|Nosaltres }vivim {al tercer pis|a la tercera planta}."),
            ex("ca-ara-029", "La nevera está al lado de la ventana.", "La nevera és al costat de la finestra."),
            ex("ca-ara-030", "El piso es viejo pero barato.", "El pis és {vell|antic} però barat."),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-03",
        title = "El meu carrer. Mi calle",
        level = "A1",
        category = "El barrio",
        explanation = """
            Describe una calle o un barrio, como el de alguien de tu familia.

            ## La familia
            - **el pare** / **la mare**: padre / madre, **els pares**: padres
            - **el germà** / **la germana**: hermano / hermana
            - **el fill** / **la filla**: hijo / hija, **els fills**: hijos
            - **l'avi** / **l'àvia**: abuelo / abuela
            - **l'oncle** / **la tia**: tío / tía
            - **el cosí** / **la cosina**: primo / prima

            ## Su, sus
            **El seu**, **la seva**, **els seus**, **les seves** significan "su" o "sus" (de él, de ella, de ellos). Concuerdan con lo que se posee, no con quien lo posee:
            - **La meva germana** viu a Gràcia. **El seu carrer** és tranquil. Mi hermana vive en Gràcia. Su calle es tranquila.
            - **El carrer de la meva àvia**: la calle de mi abuela

            ## En el barrio
            - **el barri**: barrio, **el centre**: centro
            - **la plaça**: plaza, **el parc**: parque, **la platja**: playa
            - **la botiga**: tienda, **el mercat**: mercado, **l'escola**: escuela, colegio
            - **el bar**, **el restaurant**, **la cafeteria**
            - **l'estació de metro**: estación de metro
            - **el carrer de vianants**: calle peatonal
            - **l'arbre**: árbol, **el trànsit**: tráfico
            - **els veïns**: vecinos

            ## Mucho, poco
            **Molt** y **poc** concuerdan con el sustantivo:
            |               masc.          fem.
            | singular      molt trànsit   molta gent
            | plural        molts bars     moltes botigues
            - **No hi ha gaires** arbres. No hay muchos árboles.
            - **No hi ha cap** estació. No hay ninguna estación.
            - **Hi ha alguns** bars. Hay algunos bares.

            ## Describirlo
            - **animat**: animado, **tranquil**: tranquilo, **sorollós**: ruidoso
            - **antic**: antiguo, **modern**: moderno, **bonic**: bonito
            - **ample** / **estret**: ancho / estrecho
            - **a prop de** / **lluny de**: cerca de / lejos de
            - **al final del carrer**: al final de la calle

            ## Este y aquel
            |               masc.      fem.
            | este          aquest     aquesta
            | aquel         aquell     aquella

            ## Tarea: describe la calle o el barrio de alguien de tu familia
            La meva germana viu en un barri molt animat. El seu carrer és estret i tranquil. Al seu barri hi ha moltes botigues, però no hi ha gaires arbres.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-031", "Mi hermana vive en un barrio muy animado.", "La meva germana viu {en|a} un barri molt animat."),
            ex("ca-ara-032", "Su calle es estrecha y tranquila.", "El seu carrer és estret i tranquil."),
            ex("ca-ara-033", "En su barrio hay muchas tiendas.", "Al seu barri hi ha moltes botigues.", "Hi ha moltes botigues al seu barri."),
            ex("ca-ara-034", "No hay muchos árboles.", "No hi ha {gaires|molts} arbres."),
            ex("ca-ara-035", "Mis padres viven cerca de la playa.", "Els meus pares viuen a prop de la platja."),
            ex("ca-ara-036", "Hay un parque al final de la calle.", "Hi ha un parc al final del carrer.", "Al final del carrer hi ha un parc."),
            ex("ca-ara-037", "La calle de mi abuela es muy antigua.", "El carrer de la meva àvia és molt antic."),
            ex("ca-ara-038", "Hay un mercado y una escuela.", "Hi ha un mercat i una escola."),
            ex("ca-ara-039", "Mi hermano vive en una calle peatonal.", "El meu germà viu {en|a} un carrer de vianants."),
            ex("ca-ara-040", "Los vecinos son muy simpáticos.", "Els veïns són molt {simpàtics|amables}."),
            ex("ca-ara-041", "Esta plaza es muy bonita.", "Aquesta plaça és molt bonica."),
            ex("ca-ara-042", "No hay ninguna estación de metro cerca.", "No hi ha {cap |}estació de metro a prop."),
            ex("ca-ara-043", "El barrio de mi tío está lejos del centro.", "El barri del meu oncle és lluny del centre."),
            ex("ca-ara-044", "Hay algunos bares y restaurantes.", "Hi ha {alguns|uns quants} bars i restaurants."),
            ex("ca-ara-045", "Hay mucho tráfico.", "Hi ha molt{ de|} trànsit."),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-04",
        title = "Què hi fem, aquí? ¿Qué hacemos aquí?",
        level = "A1",
        category = "La biblioteca",
        explanation = """
            Visita la biblioteca, di qué hace allí la gente y da tus datos para hacerte el carné.

            ## En la biblioteca
            - **el carnet de la biblioteca**: carné de la biblioteca
            - **el llibre**: libro, **la revista**: revista, **la pel·lícula**: película
            - **l'ordinador**: ordenador, **el wifi**: wifi
            - **agafar en préstec**: tomar prestado, **tornar**: devolver
            - **gratuït** / **gratuïta**: gratuito / gratuita

            ## El presente: tres grupos
            |             parlar      llegir       obrir
            | jo          parlo       llegeixo     obro
            | tu          parles      llegeixes    obres
            | ell/ella    parla       llegeix      obre
            | nosaltres   parlem      llegim       obrim
            | vosaltres   parleu      llegiu       obriu
            | ells/elles  parlen      llegeixen    obren
            La mayoría de los verbos en **-ir** añaden **-eix-**, como **llegir**. Unos pocos, como **obrir** y **dormir**, no.

            ## Hi: "allí"
            **Hi** sustituye a un lugar que ya se ha mencionado:
            - **Què hi fem, aquí?** ¿Qué hacemos aquí?
            - **Vas a la biblioteca? Sí, hi vaig cada dia.** ¿Vas a la biblioteca? Sí, voy cada día.

            ## Dar tus datos
            - **el nom**: nombre, **el cognom**: apellido
            - **l'adreça**: dirección, **el número de telèfon**: número de teléfono
            - **el correu electrònic**: correo electrónico, **la data de naixement**: fecha de nacimiento
            - **el DNI**: DNI, **el passaport**: pasaporte
            - **Quin és el teu nom?** / **Quina és la teva adreça?** ¿Cuál es tu nombre? / ¿Cuál es tu dirección? (tu)
            - **Quin és el seu cognom?** ¿Cuál es su apellido? (vostè)
            - **Ho pot lletrejar?** ¿Puede deletrearlo? (vostè)

            ## Pedir con cortesía
            - **Voldria** fer-me el carnet. Querría hacerme el carné.
            - **Puc** fer servir l'ordinador? ¿Puedo usar el ordenador?
            - **A quina hora obre** / **tanca**? ¿A qué hora abre / cierra?

            ## Tarea: visita la biblioteca y hazte el carné
            Bon dia, voldria fer-me el carnet de la biblioteca. Em dic Peter Smith. Ho lletrejo: S, M, I, T, H.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-046", "¿Qué hacemos aquí?", "Què hi fem, aquí?", "Què fem aquí?"),
            ex("ca-ara-047", "Querría hacerme el carné de la biblioteca.", "{Voldria|Vull} fer-me el carnet{ de la biblioteca|}."),
            ex("ca-ara-048", "¿Tiene usted el DNI o el pasaporte?", "Té el DNI o el passaport?"),
            ex("ca-ara-049", "¿Cuál es su apellido?", "Quin és el seu cognom?"),
            ex("ca-ara-050", "¿Cuál es tu dirección?", "Quina és la teva adreça?"),
            ex("ca-ara-051", "¿Cuál es tu número de teléfono?", "Quin és el teu {número de telèfon|telèfon}?"),
            ex("ca-ara-052", "¿Puede deletrearlo, por favor?", "Ho pot lletrejar, si us plau?", "Pot lletrejar-ho, si us plau?"),
            ex("ca-ara-053", "¿A qué hora abre la biblioteca?", "A quina hora obre la biblioteca?"),
            ex("ca-ara-054", "La biblioteca cierra a las ocho.", "La biblioteca tanca a les vuit."),
            ex("ca-ara-055", "¿Cuántos libros puedo llevarme?", "Quants llibres puc {agafar|agafar en préstec|endur-me}?"),
            ex("ca-ara-056", "Quiero devolver este libro.", "{|Jo }vull tornar aquest llibre."),
            ex("ca-ara-057", "Usted puede usar los ordenadores.", "{|Vostè }pot {fer servir|utilitzar} els ordinadors."),
            ex("ca-ara-058", "Aquí la gente lee y estudia.", "Aquí la gent llegeix i estudia.", "La gent llegeix i estudia aquí."),
            ex("ca-ara-059", "¿Hay wifi?", "Hi ha wifi?"),
            ex("ca-ara-060", "El carné es gratuito.", "El carnet és {gratuït|gratis}."),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-05",
        title = "Què hi ha a la nevera? ¿Qué hay en la nevera?",
        level = "A1",
        category = "La comida",
        explanation = """
            Habla de la comida, de las comidas del día y de la compra, y planifica el menú de la semana.

            ## Alimentos
            - **el pa**: pan, **la llet**: leche, **els ous**: huevos
            - **el formatge**: queso, **el pernil**: jamón, **la mantega**: mantequilla
            - **la carn**: carne, **el pollastre**: pollo, **el peix**: pescado
            - **l'arròs**: arroz, **la pasta**: pasta, **les llenties**: lentejas
            - **la fruita**: fruta, **la poma**: manzana, **la taronja**: naranja
            - **la verdura**: verdura, **l'enciam**: lechuga, **el tomàquet**: tomate, **la patata**: patata
            - **l'amanida**: ensalada, **el iogurt**: yogur, **les postres**: postre
            - **l'aigua**: agua, **el suc**: zumo, **el cafè**: café, **el te**: té

            ## Las comidas también son verbos
            |               sustantivo    verbo
            | desayuno      l'esmorzar    esmorzar
            | comida        el dinar      dinar
            | merienda      el berenar    berenar
            | cena          el sopar      sopar
            **Dinem llenties.** Comemos lentejas.

            ## Menjar y beure
            |             menjar      beure
            | jo          menjo       bec
            | tu          menges      beus
            | ell/ella    menja       beu
            | nosaltres   mengem      bevem
            | vosaltres   mengeu      beveu
            | ells/elles  mengen      beuen

            ## Los días de la semana
            **dilluns**, **dimarts**, **dimecres**, **dijous**, **divendres**, **dissabte**, **diumenge**
            - **Dilluns** dinem llenties. El lunes comemos lentejas.
            - **Els dilluns** dinem llenties. Los lunes (cada semana) comemos lentejas.

            ## Cantidades
            - **un litre de** llet: un litro de leche
            - **un quilo de** pomes: un kilo de manzanas
            - **una dotzena d'ous**: una docena de huevos
            - **una mica de** / **una mica d'**: un poco de
            - **Queda** una mica d'arròs. Queda un poco de arroz.

            ## Gustos
            **M'agrada** la fruita. Me gusta la fruta. **No m'agrada** el peix. No me gusta el pescado.

            ## Tarea: planifica el menú de la semana
            Dilluns dinem llenties i sopem peix amb amanida. Dimarts dinem arròs amb pollastre. De postres, iogurt o fruita.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-061", "¿Qué hay en la nevera?", "Què hi ha a la nevera?"),
            ex("ca-ara-062", "Hay leche, huevos y queso.", "Hi ha llet, ous i formatge."),
            ex("ca-ara-063", "No hay fruta.", "No hi ha fruita."),
            ex("ca-ara-064", "El lunes comemos lentejas.", "{Dilluns|El dilluns} {|nosaltres }dinem llenties."),
            ex("ca-ara-065", "El martes cenamos pescado y ensalada.", "{Dimarts|El dimarts} {|nosaltres }sopem peix i amanida."),
            ex("ca-ara-066", "Desayuno a las ocho.", "{|Jo }esmorzo a les vuit."),
            ex("ca-ara-067", "No como carne.", "{|Jo }no menjo carn."),
            ex("ca-ara-068", "¿Bebes café o té?", "Beus cafè o te?", "Tu beus cafè o te?"),
            ex("ca-ara-069", "Necesitamos un litro de leche.", "{|Nosaltres }necessitem un litre de llet."),
            ex("ca-ara-070", "Una docena de huevos, por favor.", "Una dotzena d'ous, si us plau."),
            ex("ca-ara-071", "Queda un poco de arroz.", "Queda una mica d'arròs."),
            ex("ca-ara-072", "Los domingos comemos paella.", "{Els diumenges|El diumenge} {|nosaltres }mengem paella."),
            ex("ca-ara-073", "Me gusta la fruta, pero no me gustan las verduras.", "M'agrada la fruita, però no m'agraden les verdures.", "M'agrada la fruita, però no m'agrada la verdura."),
            ex("ca-ara-074", "De postre, yogur o fruta.", "De postres, iogurt o fruita."),
            ex("ca-ara-075", "¿Hay zumo de naranja?", "Hi ha suc de taronja?"),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-06",
        title = "El cos. El cuerpo",
        level = "A1",
        category = "La salud",
        explanation = """
            Nombra las partes del cuerpo, di qué te duele y pide ayuda en una emergencia.

            ## El cuerpo
            - **el cap**: cabeza, **la cara**: cara, **els ulls**: ojos
            - **el nas**: nariz, **la boca**: boca, **les dents**: dientes, **l'orella**: oreja
            - **el coll**: cuello, garganta, **l'esquena**: espalda, **el pit**: pecho
            - **la panxa**: barriga, tripa
            - **el braç**: brazo, **la mà**: mano, **el dit**: dedo
            - **la cama**: pierna, **el genoll**: rodilla, **el peu**: pie

            ## Decir qué te duele
            **Fer mal** funciona como "doler": lo que duele es el sujeto, así que el verbo va en plural si es más de una cosa.
            |                 una cosa                más de una
            | a mí            em fa mal el cap        em fan mal els peus
            | a ti (tu)       et fa mal el cap        et fan mal els peus
            | a él / a ella   li fa mal el cap        li fan mal els peus
            **Tenir mal de** + parte del cuerpo dice lo mismo: **Tinc mal de cap.** Me duele la cabeza.

            ## Encontrarse mal
            - **Tinc febre.** Tengo fiebre.
            - **Tinc tos.** Tengo tos.
            - **Tinc mal de coll.** Me duele la garganta.
            - **Estic marejat** / **marejada.** Estoy mareado / mareada.
            - **Estic malalt** / **malalta.** Estoy enfermo / enferma.

            ## En una emergencia
            El número de emergencias en Cataluña, y en toda la UE, es el **112** (se dice **u, u, dos**).
            - **Necessito una ambulància.** Necesito una ambulancia.
            - **Hi ha hagut un accident.** Ha habido un accidente.
            - **Hi ha un home a terra.** Hay un hombre en el suelo.
            - **No pot respirar.** No puede respirar.

            ## Lo que pregunta el operador
            - **Què li passa?** ¿Qué le pasa? (vostè)
            - **On és?** ¿Dónde está? (vostè)
            - **Quina és l'adreça?** ¿Cuál es la dirección?

            ## Tarea: simula una llamada a los servicios de emergencias
            Bon dia, necessito una ambulància. Hi ha un home a terra i no pot respirar. Som al carrer de Mallorca, número dotze.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-076", "Me duele la cabeza.", "Em fa mal el cap.", "{|Jo }tinc mal de cap."),
            ex("ca-ara-077", "Me duelen los pies.", "Em fan mal els peus."),
            ex("ca-ara-078", "Me duele la barriga.", "{|Jo }tinc mal de panxa.", "Em fa mal la panxa."),
            ex("ca-ara-079", "Ella tiene fiebre.", "{|Ella }té febre."),
            ex("ca-ara-080", "Tengo tos y dolor de garganta.", "{|Jo }tinc tos i mal de coll."),
            ex("ca-ara-081", "Le duele mucho el brazo.", "Li fa molt de mal el braç.", "El braç li fa molt de mal."),
            ex("ca-ara-082", "Estoy mareado.", "{|Jo }estic {marejat|marejada}."),
            ex("ca-ara-083", "Mi hijo está enfermo.", "El meu fill està malalt."),
            ex("ca-ara-084", "Necesito una ambulancia.", "{|Jo }necessito una ambulància."),
            ex("ca-ara-085", "Ha habido un accidente.", "Hi ha hagut un accident."),
            ex("ca-ara-086", "Hay un hombre en el suelo.", "Hi ha un home a terra."),
            ex("ca-ara-087", "Él no puede respirar.", "{|Ell }no pot respirar."),
            ex("ca-ara-088", "¿Qué le pasa?", "Què li passa?"),
            ex("ca-ara-089", "¿Dónde está usted?", "On {és|està}{| vostè}?"),
            ex("ca-ara-090", "Estamos en la calle Mallorca, número doce.", "{Som|Estem} al carrer {de |}Mallorca, número dotze."),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-07",
        title = "On és l’ajuntament? ¿Dónde está el ayuntamiento?",
        level = "A1",
        category = "Servicios municipales",
        explanation = """
            Encuentra el camino a una oficina del ayuntamiento, preséntate allí y pide información.

            ## Servicios municipales
            - **l'ajuntament**: ayuntamiento
            - **l'oficina d'atenció ciutadana (OAC)**: oficina de atención ciudadana
            - **empadronar-se**: empadronarse (**el padró** es el padrón)
            - **el centre de salut** o **el CAP**: centro de salud
            - **la targeta sanitària**: tarjeta sanitaria
            - **la cita prèvia**: cita previa
            - **l'horari**: horario
            - **el formulari**: formulario

            ## Preguntar el camino
            - **Perdoni, on és** l'ajuntament? Perdone, ¿dónde está el ayuntamiento?
            - **És lluny?** ¿Está lejos?
            - **És a prop**, **al costat de** / **davant de** l'estació. Está cerca, al lado de / delante de la estación.

            ## Indicaciones para vostè
            |             vostè
            | anar        vagi recte          siga recto
            | girar       giri a la dreta     gire a la derecha
            | agafar      agafi el segon      tome la segunda
            **El segon carrer a l'esquerra**: la segunda calle a la izquierda. Fíjate en que **carrer** es masculino. Ordinales: **primer**, **segon**, **tercer**, **quart**, **cinquè**.

            ## En el mostrador
            - **Bon dia, em dic** Ahmed. **Voldria informació sobre** el padró. Buenos días, me llamo Ahmed. Querría información sobre el padrón.
            - **Què he de portar?** ¿Qué tengo que traer?
            - **Ha de portar** el passaport. Tiene que traer el pasaporte. (vostè)
            - **Cal cita prèvia?** ¿Hace falta cita previa?

            ## Haver de: tener que
            | jo          he de
            | tu          has de
            | ell/ella    ha de
            | nosaltres   hem de
            | vosaltres   heu de
            | ells/elles  han de

            ## Ser educado
            - **Perdoni**: perdone (vostè)
            - **Si us plau**: por favor
            - **Moltes gràcies per la seva ajuda.** Muchas gracias por su ayuda.
            - **De res.** De nada.

            ## Tarea: preséntate y pide información en una oficina del ayuntamiento
            Bon dia, em dic Ahmed. Visc al carrer de Sant Pere. Vull empadronar-me. Què he de portar?
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-091", "Perdone, ¿dónde está el ayuntamiento?", "Perdoni, on és l'ajuntament?"),
            ex("ca-ara-092", "Siga recto y gire a la izquierda.", "{Vagi|Tiri} {recte|tot recte} i giri a {l'esquerra|mà esquerra}."),
            ex("ca-ara-093", "Es la segunda calle a la derecha.", "És el segon carrer a {la dreta|mà dreta}.", "És la segona a {la dreta|mà dreta}."),
            ex("ca-ara-094", "Está al lado del centro de salud.", "És al costat del {centre de salut|CAP}."),
            ex("ca-ara-095", "¿El ayuntamiento está lejos de aquí?", "L'ajuntament {és|està} lluny d'aquí?"),
            ex("ca-ara-096", "Buenos días, querría información.", "Bon dia, voldria {|demanar }informació."),
            ex("ca-ara-097", "Vivo en la calle Sant Pere.", "{|Jo }visc al carrer {de |}Sant Pere."),
            ex("ca-ara-098", "Quiero empadronarme.", "{|Jo }vull empadronar-me.", "{|Jo }em vull empadronar."),
            ex("ca-ara-099", "¿Qué tengo que traer?", "Què he de portar?"),
            ex("ca-ara-100", "Usted tiene que traer el pasaporte.", "{|Vostè }ha de portar el passaport."),
            ex("ca-ara-101", "¿Hace falta cita previa?", "{Necessito|Cal} cita prèvia?"),
            ex("ca-ara-102", "¿Cuál es el horario?", "Quin és l'horari?"),
            ex("ca-ara-103", "La oficina abre de nueve a dos.", "L'oficina {obre|està oberta} de nou a dues."),
            ex("ca-ara-104", "¿Cómo puedo conseguir la tarjeta sanitaria?", "Com puc {demanar|aconseguir} la targeta sanitària?"),
            ex("ca-ara-105", "Muchas gracias por su ayuda.", "Moltes gràcies per {la seva ajuda|l'ajuda}."),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-08",
        title = "Cada dia. Cada día",
        level = "A1",
        category = "Rutina y planes",
        explanation = """
            Describe tu rutina diaria y queda con amigos para tomar un café.

            ## Verbos reflexivos
            Como en español, muchos verbos de la rutina llevan **em**, **et**, **es**, **ens**, **us**, **es**:
            |             llevar-se (levantarse)
            | jo          em llevo
            | tu          et lleves
            | ell/ella    es lleva
            | nosaltres   ens llevem
            | vosaltres   us lleveu
            | ells/elles  es lleven
            También **dutxar-se**: ducharse, **vestir-se** (**em vesteixo**): vestirse, **rentar-se**: lavarse, **posar-se a dormir**: ponerse a dormir.

            ## Otros verbos de la rutina
            - **esmorzar**, **dinar**, **sopar**: desayunar, comer, cenar
            - **treballar**: trabajar, **estudiar**: estudiar, **cuinar**: cocinar
            - **mirar la televisió**: ver la televisión

            ## Con qué frecuencia
            - **sempre**: siempre, **normalment**: normalmente
            - **sovint**: a menudo, **a vegades**: a veces
            - **cada dia**: cada día
            - **mai**: nunca. Detrás del verbo necesita **no**: **No miro mai la tele.** No veo nunca la tele.

            ## Decir la hora
            - **A quina hora...?** ¿A qué hora...?
            - **a la una**, **a les dues**, **a les set**: a la una, a las dos, a las siete
            - **a les cinc i mitja** o **a dos quarts de sis**: a las cinco y media
            - **al matí**, **a la tarda**, **al vespre**, **a la nit**: por la mañana, por la tarde, al anochecer, por la noche
            - **de dilluns a divendres**: de lunes a viernes

            ## Hacer planes
            - **Fem un cafè?** ¿Tomamos un café?
            - **Quedem dimarts a la tarda?** ¿Quedamos el martes por la tarde?
            - **Et va bé dijous?** ¿Te va bien el jueves?
            - **Sí, em va bé.** / **No, dimarts no em va bé.** Sí, me va bien. / No, el martes no me va bien.
            - **Ho sento, no puc.** Lo siento, no puedo.
            - **D'acord! Ens veiem a les cinc.** ¡De acuerdo! Nos vemos a las cinco.

            ## Tarea: queda para tomar un café con dos compañeros de clase
            Fem un cafè? Dimarts no em va bé. Et va bé dijous a la tarda? D'acord, ens veiem a dos quarts de sis a la cafeteria.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-106", "Me levanto a las siete.", "{|Jo }em llevo a les set."),
            ex("ca-ara-107", "Me ducho y me visto.", "{|Jo }em dutxo i em vesteixo."),
            ex("ca-ara-108", "Siempre desayuno en casa.", "{|Jo }sempre esmorzo a casa.", "{|Jo }esmorzo sempre a casa."),
            ex("ca-ara-109", "¿A qué hora cenas?", "A quina hora sopes{| tu}?"),
            ex("ca-ara-110", "Trabajo de lunes a viernes.", "{|Jo }treballo de dilluns a divendres."),
            ex("ca-ara-111", "No veo nunca la televisión.", "{|Jo }no miro mai la {televisió|tele}.", "{|Jo }mai {no |}miro la {televisió|tele}."),
            ex("ca-ara-112", "Los sábados me levanto tarde.", "{Els dissabtes|El dissabte} em llevo tard."),
            ex("ca-ara-113", "Mi marido cocina cada día.", "El meu marit cuina {cada dia|tots els dies}."),
            ex("ca-ara-114", "¿Tomamos un café?", "{Fem|Prenem} un cafè?"),
            ex("ca-ara-115", "¿Quedamos el martes por la tarde?", "Quedem {|el }dimarts a la tarda?"),
            ex("ca-ara-116", "El martes no me va bien.", "{Dimarts|El dimarts} no em va bé.", "No em va bé {|el }dimarts."),
            ex("ca-ara-117", "¿Te va bien el jueves?", "Et va bé {|el }dijous?", "{|El }dijous et va bé?"),
            ex("ca-ara-118", "Lo siento, el miércoles no puedo.", "Ho sento, {|el }dimecres no puc.", "Ho sento, no puc {|el }dimecres."),
            ex("ca-ara-119", "Nos vemos a las cinco y media en la cafetería.", "Ens veiem a {dos quarts de sis|les cinc i mitja} a la cafeteria."),
            ex("ca-ara-120", "¡De acuerdo, hasta el jueves!", "D'acord, fins {|el }dijous!"),
        ),
    ),
    Lesson(
        id = "ca-ara-lesson-09",
        title = "Què necessito? ¿Qué necesito?",
        level = "A1",
        category = "Por la ciudad",
        explanation = """
            Di qué necesitas, pregunta dónde se compran las cosas y cuánto cuestan, y describe lugares de la ciudad a partir de fotos.

            ## Necesitar algo
            - **Necessito** un bitllet. Necesito un billete.
            - **Necessito comprar** segells. Necesito comprar sellos.
            - **Cal** + infinitivo o sustantivo significa "hace falta", para cualquiera: **Cal agafar el metro.** Hay que coger el metro. **No cal cotxe.** No hace falta coche.
            - **Necessites alguna cosa?** ¿Necesitas algo? (tu)

            ## Dónde comprarlo
            - **On puc comprar** segells? ¿Dónde puedo comprar sellos?
            - **a l'estanc**: en el estanco (sellos, billetes de autobús)
            - **a la farmàcia**: en la farmacia, **al mercat**: en el mercado
            - **la botiga de roba**: tienda de ropa
            - **Els pots comprar a l'estanc.** Los puedes comprar en el estanco. **Els** sustituye a un sustantivo masculino plural, y **les**, a uno femenino.

            ## Precios
            - **Quant costa?** o **Quant val?** ¿Cuánto cuesta? / ¿Cuánto vale?
            - **Quant costen?** ¿Cuánto cuestan?
            - **Costa vint-i-cinc euros.** Cuesta veinticinco euros.

            ## Números a partir del 20
            | 20  vint          21  vint-i-un      25  vint-i-cinc
            | 30  trenta        31  trenta-un      40  quaranta
            | 50  cinquanta     60  seixanta       70  setanta
            | 80  vuitanta      90  noranta        100 cent

            ## Describir una foto
            - **En aquesta foto hi ha** un mercat. En esta foto hay un mercado.
            - **Això és** la catedral. Esto es la catedral.
            - **Aquell edifici és** l'ajuntament. Aquel edificio es el ayuntamiento.
            - **el museu**: museo, **la catedral**: catedral, **el port**: puerto, **l'edifici**: edificio

            ## Moverse por la ciudad
            - **el metro**, **l'autobús** o **el bus**, **el tren**, **la bicicleta**
            - **Per anar a** la platja, **cal agafar** el metro. Para ir a la playa, hay que coger el metro.
            - **És a deu minuts a peu.** Está a diez minutos a pie.

            ## Tarea: explica cosas de la ciudad a partir de fotos (una gincana)
            En aquesta foto hi ha un mercat. Hi venen fruita i verdura. Per anar-hi, cal agafar el metro. És a deu minuts a peu de la plaça.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-ara-121", "¿Qué necesito?", "Què necessito?"),
            ex("ca-ara-122", "Necesito comprar un billete de autobús.", "{|Jo }necessito comprar un bitllet {d'autobús|de bus}."),
            ex("ca-ara-123", "¿Dónde puedo comprar sellos?", "On puc comprar segells?"),
            ex("ca-ara-124", "Los puedes comprar en el estanco.", "Els pots comprar a l'estanc.", "Pots comprar-los a l'estanc."),
            ex("ca-ara-125", "¿Cuánto cuesta esta chaqueta?", "Quant {costa|val} aquesta jaqueta?"),
            ex("ca-ara-126", "Cuesta veinticinco euros.", "{Costa|Val} vint-i-cinc euros."),
            ex("ca-ara-127", "¿Necesitas algo?", "Necessites alguna cosa?", "Et cal alguna cosa?", "Tu necessites alguna cosa?"),
            ex("ca-ara-128", "En esta foto hay un mercado.", "En aquesta foto hi ha un mercat.", "Hi ha un mercat en aquesta foto."),
            ex("ca-ara-129", "Esta es la catedral.", "{Això|Aquesta} és la catedral."),
            ex("ca-ara-130", "Aquel edificio es el ayuntamiento.", "Aquell edifici és l'ajuntament."),
            ex("ca-ara-131", "Para ir a la playa, hay que coger el metro.", "Per anar a la platja, cal agafar el metro.", "Per anar a la platja, {has|s'ha} d'agafar el metro."),
            ex("ca-ara-132", "El museo es gratuito los domingos.", "El museu és {gratuït|gratis} {els diumenges|el diumenge}."),
            ex("ca-ara-133", "En la farmacia venden medicamentos.", "A la farmàcia venen medicaments.", "Venen medicaments a la farmàcia."),
            ex("ca-ara-134", "En la ciudad no hace falta coche.", "A la ciutat no cal cotxe.", "No cal cotxe a la ciutat."),
            ex("ca-ara-135", "Está a diez minutos a pie.", "{És|Està} a deu minuts {a peu|caminant}."),
        ),
    ),
)
