package com.subjunctify

// The content of the Catalan A1 course, in teaching order, using central Catalan forms. The prompts
// and notes are in Spanish from Spain. See Exercise for the `{a|b}` answer syntax, and Explanation in
// MainActivity for the markup used in the notes.

private const val COMMUNICATION = "Comunicación"
private const val BASIC_VERBS = "Verbos: lo esencial"
private const val PRESENT = "Verbos: presente"
private const val NOUNS = "Sustantivos y adjetivos"
private const val NUMBERS = "Números y horas"
private const val POSITION = "Posición y orden"
private const val TOWN = "Por la ciudad"

private fun ex(id: String, spanish: String, pattern: String, vararg alsoAccepted: String) =
    Exercise(id, spanish, pattern, *alsoAccepted)

val catalanA1Lessons: List<Lesson> = listOf(
    Lesson(
        id = "ca-a1-lesson-01",
        title = "Saludos y presentaciones",
        level = "A1",
        category = COMMUNICATION,
        explanation = """
            Empieza por las frases que usarás cada día.

            ## Saludos
            - **Hola!** ¡Hola!
            - **Bon dia!** ¡Buenos días!
            - **Bona tarda!** ¡Buenas tardes!
            - **Bona nit!** ¡Buenas noches!
            - **Adéu!** ¡Adiós!
            - **Fins demà!** ¡Hasta mañana!

            ## Presentarse
            - **Com et dius?** ¿Cómo te llamas?
            - **Em dic** Anna. Me llamo Anna.
            - **D'on ets?** ¿De dónde eres?
            - **Sóc de** Londres. Soy de Londres.
            - **Molt de gust!** ¡Mucho gusto!

            ## Ser educado
            - **Si us plau.** Por favor.
            - **Gràcies** o **Moltes gràcies.** Gracias o muchas gracias.
            - **De res.** De nada.
            - **Perdona.** Perdona. (informal)
            - **Perdoni.** Perdone. (formal)

            ## Formal o informal
            Como en español, se usa **tu** con los amigos y **vostè** (usted) con desconocidos y en situaciones formales.

            ## Sin signos de apertura
            El catalán no usa **¿** ni **¡**: solo se escriben al final, como en **Com et dius?**
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-001", "¡Buenos días!", "Bon dia!"),
            ex("ca-a1-002", "¡Buenas tardes!", "Bona tarda!"),
            ex("ca-a1-003", "¡Buenas noches y hasta mañana!", "Bona nit i fins demà!"),
            ex("ca-a1-004", "¿Cómo te llamas?", "Com et dius?"),
            ex("ca-a1-005", "Me llamo Anna.", "Em dic Anna."),
            ex("ca-a1-006", "¿De dónde eres?", "D'on ets?"),
            ex("ca-a1-007", "Soy de Londres.", "{|Jo }sóc de Londres."),
            ex("ca-a1-008", "¡Mucho gusto!", "Molt de gust!"),
            ex("ca-a1-009", "Muchas gracias.", "Moltes gràcies."),
            ex("ca-a1-010", "De nada.", "De res."),
            ex("ca-a1-011", "Un café, por favor.", "Un cafè, si us plau."),
            ex("ca-a1-012", "Perdone, ¿dónde está la estación?", "Perdoni, on és l'estació?"),
            ex("ca-a1-013", "¿Cómo estás?", "Com estàs?", "Com va?"),
            ex("ca-a1-014", "Estoy muy bien, gracias.", "{|Jo }estic molt bé, gràcies."),
            ex("ca-a1-015", "¡Adiós, Marta!", "Adéu, Marta!"),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-02",
        title = "Ser y estar",
        level = "A1",
        category = BASIC_VERBS,
        explanation = """
            Como el español, el catalán tiene dos verbos para "ser" y "estar", pero no siempre se usan igual.

            ## Formas
            |             ser    estar
            | jo          sóc    estic
            | tu          ets    estàs
            | ell/ella    és     està
            | nosaltres   som    estem
            | vosaltres   sou    esteu
            | ells/elles  són    estan

            ## Ser: quién o qué es algo
            - **Sóc** professor. Soy profesor.
            - **És** de Girona. Es de Girona.
            - La casa **és** gran. La casa es grande.

            ## Estar: cómo está alguien ahora
            - **Estic** cansat. Estoy cansado.
            - **Està** content. Está contento.

            ## Dónde está algo
            Aquí está la gran diferencia con el español: para la ubicación, el catalán usa normalmente **ser**.
            - Barcelona **és** a Catalunya. Barcelona está en Cataluña.
            - La Marta **és** a casa. Marta está en casa. (con personas también se oye mucho **està**)

            Fíjate también en que "en" suele ser **a**: **a** Catalunya, **a** casa.

            ## Los nombres
            Al hablar, los nombres de persona suelen llevar artículo: **la** Marta, **en** Pau.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-016", "Soy profesor.", "{|Jo }sóc {professor|professora|mestre|mestra}."),
            ex("ca-a1-017", "Ella es de Girona.", "{|Ella }és de Girona."),
            ex("ca-a1-018", "Somos estudiantes.", "{|Nosaltres }som {estudiants|alumnes}."),
            ex("ca-a1-019", "¿Eres inglés?", "Ets anglès?", "Ets anglesa?", "Tu ets anglès?", "Tu ets anglesa?"),
            ex("ca-a1-020", "La casa es grande.", "La casa és gran."),
            ex("ca-a1-021", "Estoy cansado.", "{|Jo }{estic cansat|estic cansada}."),
            ex("ca-a1-022", "Él está muy contento hoy.", "Avui {|ell }està molt content.", "{|Ell }està molt content avui."),
            ex("ca-a1-023", "Marta está enferma.", "La Marta està malalta."),
            ex("ca-a1-024", "¿Cómo estáis?", "Com esteu?"),
            ex("ca-a1-025", "Barcelona está en Cataluña.", "Barcelona és a Catalunya."),
            ex("ca-a1-026", "Pau está en casa.", "En Pau és a casa.", "En Pau està a casa.", "El Pau és a casa.", "El Pau està a casa."),
            ex("ca-a1-027", "Sois muy amables.", "{|Vosaltres }sou molt {amables|simpàtics|simpàtiques}."),
            ex("ca-a1-028", "Son de Valencia.", "{|Ells |Elles }són de València."),
            ex("ca-a1-029", "Estamos bien.", "{|Nosaltres }estem bé."),
            ex("ca-a1-030", "Marta es inteligente.", "La Marta és intel·ligent."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-03",
        title = "Artículos y género",
        level = "A1",
        category = NOUNS,
        explanation = """
            Todos los sustantivos catalanes son masculinos o femeninos, como en español.

            ## Artículos determinados: el, la, los, las
            |             singular   plural
            | masculino   el         els
            | femenino    la         les

            ## Delante de vocal o h
            En singular, **el** y **la** suelen convertirse en **l'**:
            - **l'**home, **l'**amic, **l'**hora, **l'**amiga

            ## Artículos indeterminados: un, una, unos, unas
            - **un** llibre, **una** taula
            - **uns** llibres, **unes** taules

            ## Cómo saber el género
            - Las palabras acabadas en **-a** suelen ser femeninas: la casa, la taula.
            - Muchas otras son masculinas: el gos, el cotxe.
            - Algunas hay que aprenderlas: **la** clau, **el** dia, **la** llet.

            ## Cuidado: no siempre coincide con el español
            - **la** dent (el diente)
            - **el** senyal (la señal)
            - **el** carrer (la calle)

            ## De masculino a femenino
            - el noi → la noia
            - el gat → la gata
            - el professor → la professora
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-031", "El perro es grande.", "El gos és gran."),
            ex("ca-a1-032", "La mesa es pequeña.", "La taula és petita."),
            ex("ca-a1-033", "El hombre está aquí.", "L'home és aquí.", "L'home està aquí."),
            ex("ca-a1-034", "El amigo es de Lleida.", "L'amic és de Lleida."),
            ex("ca-a1-035", "Tengo un libro.", "{|Jo }tinc un llibre."),
            ex("ca-a1-036", "Ella tiene una casa.", "{|Ella }té una casa."),
            ex("ca-a1-037", "El chico y la chica son amigos.", "El noi i la noia són amics."),
            ex("ca-a1-038", "La escuela está cerca.", "L'escola és a prop."),
            ex("ca-a1-039", "El coche es nuevo.", "El cotxe és nou."),
            ex("ca-a1-040", "La mujer es médica.", "La dona és metgessa.", "La dona és doctora."),
            ex("ca-a1-041", "La llave está en la mesa.", "La clau és a la taula.", "La clau és sobre la taula."),
            ex("ca-a1-042", "El gato es negro.", "El gat és negre."),
            ex("ca-a1-043", "Quiero un café y un vaso de agua.", "{|Jo }vull un cafè i un got d'aigua."),
            ex("ca-a1-044", "El hotel está en el centro.", "L'hotel és al centre."),
            ex("ca-a1-045", "Es un buen día.", "És un bon dia."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-04",
        title = "Plurales y adjetivos",
        level = "A1",
        category = NOUNS,
        explanation = """
            Los adjetivos concuerdan con el sustantivo y normalmente van detrás.

            ## Cómo se forma el plural
            - La mayoría de palabras añaden **-s**: el gat → els gat**s**
            - Las acabadas en **-a** cambian a **-es**: la casa → les cas**es**
            - Algunos cambios de ortografía: la plaça → les pla**ces**, l'amiga → les ami**gues**
            - Muchas palabras acabadas en **-s** añaden **-os**: el gos → els gos**sos**

            ## Concordancia del adjetivo
            |             sing.     plural
            | masculino   petit     petits
            | femenino    petita    petites

            ## Ejemplos
            - un cotxe **petit**, uns cotxes **petits**
            - una casa **petita**, unes cases **petites**

            ## Igual en los dos géneros
            Muchos adjetivos acabados en **-e** o en consonante tienen una sola forma en singular:
            - un home **gran**, una dona **gran**
            - els homes **grans**, les dones **grans**
            - **interessant**, **interessants**

            ## Adjetivos útiles
            **gran** (grande), **petit** (pequeño), **nou/nova** (nuevo), **vell/vella** (viejo), **bonic/bonica** (bonito), **alt** (alto), **baix** (bajo), **car** (caro), **barat** (barato), **simpàtic** (simpático)
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-046", "Los gatos son pequeños.", "Els gats són petits."),
            ex("ca-a1-047", "Las casas son grandes.", "Les cases són grans."),
            ex("ca-a1-048", "Los perros son muy simpáticos.", "Els gossos són molt simpàtics.", "Els gossos són molt bonics."),
            ex("ca-a1-049", "Tengo dos libros nuevos.", "{|Jo }tinc dos llibres nous."),
            ex("ca-a1-050", "Ella tiene un coche nuevo.", "{|Ella }té un cotxe nou."),
            ex("ca-a1-051", "Las mesas son nuevas.", "Les taules són noves."),
            ex("ca-a1-052", "Es una ciudad bonita.", "És una ciutat bonica."),
            ex("ca-a1-053", "Son unas plazas muy bonitas.", "Són unes places molt boniques.", "Són places molt boniques."),
            ex("ca-a1-054", "Mis amigas son altas.", "Les meves amigues són altes."),
            ex("ca-a1-055", "El hombre viejo es bajo.", "L'home vell és baix."),
            ex("ca-a1-056", "Las manzanas son caras.", "Les pomes són cares."),
            ex("ca-a1-057", "Estos zapatos son baratos.", "Aquestes sabates són barates."),
            ex("ca-a1-058", "Tenemos unos libros interesantes.", "{|Nosaltres }tenim uns llibres interessants."),
            ex("ca-a1-059", "Las chicas son simpáticas.", "Les noies són simpàtiques."),
            ex("ca-a1-060", "Los chicos son altos.", "Els nois són alts."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-05",
        title = "Tenir y hi ha",
        level = "A1",
        category = BASIC_VERBS,
        explanation = """
            **Tenir** significa "tener", y **hi ha** significa "hay".

            ## Tenir
            | jo          tinc
            | tu          tens
            | ell/ella    té
            | nosaltres   tenim
            | vosaltres   teniu
            | ells/elles  tenen

            ## Edad y sensaciones
            Igual que en español, se usa tenir:
            - **Tinc** vint anys. Tengo veinte años.
            - **Tinc** gana. Tengo hambre.
            - **Tinc** set. Tengo sed.
            - **Tinc** son. Tengo sueño.
            - **Tinc** fred / calor. Tengo frío / calor.

            ## Cuidado: gana
            En catalán, **gana** es "hambre", no "ganas".

            ## Hi ha
            La misma forma sirve para singular y plural:
            - **Hi ha** un banc. Hay un banco.
            - **Hi ha** molts turistes. Hay muchos turistas.
            - **No hi ha** pa. No hay pan.
            - **Hi ha** llet? ¿Hay leche?

            ## Obligación
            "Tener que" se dice **haver de** + infinitivo: **He de** treballar. Tengo que trabajar.
            Evita "tinc que": es un castellanismo.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-061", "Tengo veinte años.", "{|Jo }tinc vint anys."),
            ex("ca-a1-062", "¿Cuántos años tienes?", "Quants anys tens?"),
            ex("ca-a1-063", "Tengo hambre.", "{|Jo }tinc gana."),
            ex("ca-a1-064", "¿Tienes sed?", "Tens set?", "Tu tens set?"),
            ex("ca-a1-065", "Tenemos frío.", "{|Nosaltres }tenim fred."),
            ex("ca-a1-066", "Ella tiene dos hermanos.", "{|Ella }té dos germans."),
            ex("ca-a1-067", "¿Tenéis coche?", "Teniu cotxe?", "Vosaltres teniu cotxe?"),
            ex("ca-a1-068", "Tienen una casa grande.", "{|Ells |Elles }tenen una casa gran."),
            ex("ca-a1-069", "Hay un banco cerca.", "Hi ha un banc a prop."),
            ex("ca-a1-070", "Hay muchos turistas.", "Hi ha molts turistes."),
            ex("ca-a1-071", "No hay pan.", "No hi ha pa."),
            ex("ca-a1-072", "¿Hay leche?", "Hi ha llet?"),
            ex("ca-a1-073", "Hay un gato en el jardín.", "Hi ha un gat al jardí."),
            ex("ca-a1-074", "Hoy no tengo tiempo.", "Avui {|jo }no tinc temps.", "{|Jo }no tinc temps avui."),
            ex("ca-a1-075", "Tengo que trabajar.", "{|Jo }he de treballar."),
        ),
    ),
    // Lessons 13 and 14 were added later but are taught here; IDs only ever count up, whatever the order.
    Lesson(
        id = "ca-a1-lesson-13",
        title = "Habitaciones y muebles",
        level = "A1",
        category = NOUNS,
        explanation = """
            Aprende las partes de una casa y lo que hay en ellas.

            ## Las habitaciones
            - **la sala d'estar** o **la sala**: el salón, la sala de estar
            - **el dormitori** o **l'habitació**: el dormitorio, la habitación
            - **el menjador**: el comedor
            - **la cuina**: la cocina
            - **el bany**: el baño

            ## En el salón
            **el sofà** (sofá), **la butaca** (butaca, sillón), **la televisió** o **la tele** (televisión), **el llum** (lámpara)

            ## En el dormitorio
            **el llit** (cama), **l'armari** (armario), **la calaixera** (cómoda)

            ## En el comedor
            **la taula** (mesa), **la cadira** (silla)

            ## En la cocina
            **la nevera** (nevera), **el forn** (horno), **la pica** (fregadero)

            ## En el baño
            **el lavabo** (lavabo), **la dutxa** (ducha), **la banyera** (bañera), **el vàter** (váter), **el mirall** (espejo)

            ## El lavabo
            Como en español, **el lavabo** es el lavamanos pero también el aseo: **On és el lavabo?**

            ## Por la casa
            **el pis** (piso), **la finestra** (ventana), **la porta** (puerta), **el jardí** (jardín), **la terrassa** (terraza)

            ## Cuidado con el género
            **el llit** es masculino, aunque "cama" sea femenino en español.

            ## En una habitación
            Donde el español dice "en", el catalán dice **a**, y **a** + **el** se convierte en **al**:
            - **al** menjador, **al** bany
            - **a la** cuina, **a l'**habitació
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-181", "Hay un sofá en el salón.", "Hi ha un sofà a la sala{ d'estar|}.", "A la sala{ d'estar|} hi ha un sofà."),
            ex("ca-a1-182", "La televisión está en el salón.", "La {televisió|tele} és a la sala{ d'estar|}."),
            ex("ca-a1-183", "El dormitorio es muy grande.", "{El dormitori|L'habitació} és molt gran."),
            ex("ca-a1-184", "Hay una cama y un armario en el dormitorio.", "Hi ha un llit i un armari {al dormitori|a l'habitació}.", "{Al dormitori|A l'habitació} hi ha un llit i un armari."),
            ex("ca-a1-185", "La cómoda es nueva.", "La calaixera és nova."),
            ex("ca-a1-186", "Hay seis sillas en el comedor.", "Hi ha sis cadires al menjador.", "Al menjador hi ha sis cadires."),
            ex("ca-a1-187", "La mesa y las sillas son viejas.", "La taula i les cadires són velles."),
            ex("ca-a1-188", "El baño es pequeño.", "El bany és petit."),
            ex("ca-a1-189", "Hay un lavabo y un espejo en el baño.", "Hi ha {un lavabo|una pica} i un mirall al bany.", "Al bany hi ha {un lavabo|una pica} i un mirall."),
            ex("ca-a1-190", "La cocina tiene una ventana grande.", "La cuina té una finestra gran."),
            ex("ca-a1-191", "No hay nevera en la cocina.", "No hi ha nevera a la cuina.", "A la cuina no hi ha nevera."),
            ex("ca-a1-192", "¿Hay ducha?", "Hi ha {|una }dutxa?"),
            ex("ca-a1-193", "El piso tiene dos dormitorios y un baño.", "El pis té {dos dormitoris|dues habitacions} i un bany."),
            ex("ca-a1-194", "El sofá es muy cómodo.", "El sofà és molt còmode."),
            ex("ca-a1-195", "La casa tiene un jardín y una terraza.", "La casa té un jardí i una terrassa."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-14",
        title = "Dónde están las cosas y números ordinales",
        level = "A1",
        category = POSITION,
        explanation = """
            Di dónde está algo y qué lugar ocupa en una serie.

            ## Dónde están las cosas
            - **a sobre de** o **damunt de**: encima de, sobre
            - **per sobre de**: por encima de
            - **sota** o **a sota de**: debajo de
            - **davant de**: delante de
            - **darrere de**: detrás de
            - **al costat de**: al lado de
            - **a l'esquerra (de)**: a la izquierda (de)
            - **a la dreta (de)**: a la derecha (de)

            ## Con ser
            Para la ubicación se prefiere **ser**, aunque en español se diga "estar": El gat **és** sota el llit. El gato está debajo de la cama.

            ## de + el se convierte en del
            - davant **del** sofà, al costat **del** llit
            - davant **de la** taula, al costat **de l'**armari

            ## Números ordinales
            |      masc.     fem.
            | 1.º  primer    primera
            | 2.º  segon     segona
            | 3.º  tercer    tercera
            | 4.º  quart     quarta
            | 5.º  cinquè    cinquena
            | 6.º  sisè      sisena
            | 7.º  setè      setena
            | 8.º  vuitè     vuitena
            | 9.º  novè      novena
            | 10.º desè      desena

            ## Concordancia
            Los ordinales concuerdan con el sustantivo y van delante:
            - el **primer** pis, la **primera** porta
            - els **primers** dies, les **primeres** cases

            ## Pisos y puertas
            Como en España, las direcciones dan el piso y luego la puerta, así que **segon primera** (2n 1a) es el segundo primera. La planta baja es **la planta baixa**.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-196", "La lámpara está encima de la cómoda.", "{El llum|La làmpada} és {a sobre de|damunt de|a sobre|sobre} la calaixera."),
            ex("ca-a1-197", "El gato está debajo de la cama.", "El gat {és|està} {sota el|a sota del} llit."),
            ex("ca-a1-198", "La televisión está delante del sofá.", "La {televisió|tele} és davant del sofà."),
            ex("ca-a1-199", "El jardín está detrás de la casa.", "El jardí és darrere {de |}la casa."),
            ex("ca-a1-200", "La silla está al lado de la mesa.", "La cadira és al costat de la taula."),
            ex("ca-a1-201", "El baño está a la izquierda.", "El bany és a l'esquerra."),
            ex("ca-a1-202", "El armario está a la derecha de la cama.", "L'armari és a la dreta del llit."),
            ex("ca-a1-203", "Hay un espejo encima del lavabo.", "Hi ha un mirall {a sobre del|per sobre del|damunt del} lavabo."),
            ex("ca-a1-204", "Es la primera puerta a la izquierda.", "És la primera porta a l'esquerra."),
            ex("ca-a1-205", "El baño es la segunda puerta a la derecha.", "El bany és la segona porta a la dreta."),
            ex("ca-a1-206", "La oficina está en el tercer piso.", "L'oficina és {al tercer pis|a la tercera planta}."),
            ex("ca-a1-207", "Estamos en el décimo piso.", "{|Nosaltres }{som|estem} al desè pis.", "{|Nosaltres }{som|estem} a la desena planta."),
            ex("ca-a1-208", "Es la quinta calle a la derecha.", "És el cinquè carrer a la dreta."),
            ex("ca-a1-209", "La séptima casa es muy bonita.", "La setena casa és molt bonica."),
            ex("ca-a1-210", "Es la novena vez.", "És la novena vegada.", "És el novè cop."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-06",
        title = "Presente: verbos en -ar",
        level = "A1",
        category = PRESENT,
        explanation = """
            La mayoría de verbos catalanes acaban en **-ar**, y son los más regulares.

            ## Formas: parlar (hablar)
            | jo          parlo
            | tu          parles
            | ell/ella    parla
            | nosaltres   parlem
            | vosaltres   parleu
            | ells/elles  parlen

            ## Los pronombres son opcionales
            Como en español, la terminación ya indica quién hace la acción, así que basta con **Parlo català**. Usa **jo** o **tu** solo para dar énfasis.

            ## Usted
            **Vostè** va con la forma de "ell/ella": **Vostè parla** anglès?

            ## Verbos útiles
            - **parlar** hablar
            - **treballar** trabajar
            - **estudiar** estudiar
            - **comprar** comprar
            - **menjar** comer
            - **escoltar** escuchar
            - **mirar** mirar, ver
            - **arribar** llegar
            - **agafar** coger
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-076", "Hablo catalán.", "{|Jo }parlo català."),
            ex("ca-a1-077", "¿Hablas inglés?", "Parles anglès?", "Tu parles anglès?"),
            ex("ca-a1-078", "Ella trabaja en un hospital.", "{|Ella }treballa en un hospital.", "{|Ella }treballa a un hospital."),
            ex("ca-a1-079", "Estudiamos en casa.", "{|Nosaltres }estudiem a casa."),
            ex("ca-a1-080", "¿Compráis pan aquí?", "Compreu pa aquí?", "Vosaltres compreu pa aquí?"),
            ex("ca-a1-081", "Comen a las dos.", "{|Ells |Elles }mengen a les dues."),
            ex("ca-a1-082", "Escucho la radio.", "{|Jo }escolto la ràdio."),
            ex("ca-a1-083", "Ves mucho la televisión.", "{|Tu }mires molt la televisió.", "{|Tu }mires molta televisió.", "{|Tu }veus molt la televisió."),
            ex("ca-a1-084", "El tren llega a las ocho.", "El tren arriba a les vuit."),
            ex("ca-a1-085", "Cojo el autobús cada día.", "{|Jo }agafo l'autobús cada dia.", "{|Jo }agafo l'autobús tots els dies."),
            ex("ca-a1-086", "¿Habla usted francés?", "Parla francès?", "Vostè parla francès?"),
            ex("ca-a1-087", "No trabajo los domingos.", "{|Jo }no treballo els diumenges.", "{|Jo }no treballo el diumenge."),
            ex("ca-a1-088", "Compramos fruta en el mercado.", "{|Nosaltres }comprem fruita al mercat."),
            ex("ca-a1-089", "Mi hermana estudia medicina.", "La meva germana estudia medicina."),
            ex("ca-a1-090", "Hablan muy deprisa.", "{|Ells |Elles }parlen molt de pressa.", "{|Ells |Elles }parlen molt ràpid."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-07",
        title = "Presente: otros verbos",
        level = "A1",
        category = PRESENT,
        explanation = """
            Los verbos en **-re**, **-er** e **-ir** siguen otros modelos.

            ## Viure (vivir) y beure (beber)
            |             viure   beure
            | jo          visc    bec
            | tu          vius    beus
            | ell/ella    viu     beu
            | nosaltres   vivim   bevem
            | vosaltres   viviu   beveu
            | ells/elles  viuen   beuen

            ## Verbos en -ir: dos grupos
            |             dormir   servir
            | jo          dormo    serveixo
            | tu          dorms    serveixes
            | ell/ella    dorm     serveix
            | nosaltres   dormim   servim
            | vosaltres   dormiu   serviu
            | ells/elles  dormen   serveixen

            La mayoría de verbos en -ir añaden **-eix-** como servir, por ejemplo **llegir** (leer). Unos pocos, como **obrir** (abrir), no: **obro, obres, obre**.

            ## Otros verbos frecuentes
            - **aprendre** (aprender): aprenc, aprens, aprèn, aprenem, apreneu, aprenen
            - **llegir** (leer): llegeixo, llegeixes, llegeix, llegim, llegiu, llegeixen
            - **escriure** (escribir): escric, escrius, escriu, escrivim, escriviu, escriuen

            ## Cuidado: el presente continuo
            "Estamos aprendiendo" puede ser **estem aprenent**, pero el catalán prefiere el presente simple: **aprenem**.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-091", "Vivo en Barcelona.", "{|Jo }visc a Barcelona."),
            ex("ca-a1-092", "¿Dónde vives?", "On vius?", "On vius tu?"),
            ex("ca-a1-093", "Viven en un pueblo pequeño.", "{|Ells |Elles }viuen en un poble petit.", "{|Ells |Elles }viuen a un poble petit."),
            ex("ca-a1-094", "Bebo mucha agua.", "{|Jo }bec molta aigua."),
            ex("ca-a1-095", "¿Bebéis vino?", "Beveu vi?", "Vosaltres beveu vi?"),
            ex("ca-a1-096", "Ella no bebe café.", "{|Ella }no beu cafè."),
            ex("ca-a1-097", "Duermo ocho horas.", "{|Jo }dormo vuit hores."),
            ex("ca-a1-098", "El bebé duerme mucho.", "El nadó dorm molt."),
            ex("ca-a1-099", "Leo el periódico cada día.", "{|Jo }llegeixo el diari cada dia.", "{|Jo }llegeixo el diari tots els dies."),
            ex("ca-a1-100", "Él lee un libro.", "{|Ell }llegeix un llibre."),
            ex("ca-a1-101", "Estamos aprendiendo catalán.", "{|Nosaltres }aprenem català.", "{|Nosaltres }estem aprenent català."),
            ex("ca-a1-102", "Escribo una carta.", "{|Jo }escric una carta."),
            ex("ca-a1-103", "Vivimos cerca del mar.", "{|Nosaltres }vivim a prop del mar."),
            ex("ca-a1-104", "La tienda abre a las nueve.", "La botiga obre a les nou."),
            ex("ca-a1-105", "Escribes muy bien.", "{|Tu }escrius molt bé."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-08",
        title = "Anar, fer, voler y poder",
        level = "A1",
        category = BASIC_VERBS,
        explanation = """
            Estos cuatro verbos tan frecuentes son irregulares y conviene aprenderlos pronto.

            ## Formas
            |             anar   fer    voler  poder
            | jo          vaig   faig   vull   puc
            | tu          vas    fas    vols   pots
            | ell/ella    va     fa     vol    pot
            | nosaltres   anem   fem    volem  podem
            | vosaltres   aneu   feu    voleu  podeu
            | ells/elles  van    fan    volen  poden

            **Anar** es "ir", **fer** es "hacer", **voler** es "querer" y **poder** es "poder".

            ## Ir a un sitio
            - **Vaig a** Barcelona. Voy a Barcelona.
            - **a** + **el** se convierte en **al**: Vaig **al** mercat.
            - **de** + **el** se convierte en **del**: Vinc **del** mercat.

            ## Cuidado: vaig + infinitivo
            Parece "voy a...", pero es un pasado:
            - **Vaig menjar.** Comí.
            - Para hablar del futuro, usa **Menjaré** (comeré).

            ## Fer
            - **Què fas?** ¿Qué haces?
            - **Fa** sol. Hace sol.
            - **Fa** fred / calor. Hace frío / calor.

            ## Voler y poder + infinitivo
            - **Vull** menjar. Quiero comer.
            - **Puc** entrar? ¿Puedo entrar?
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-106", "Voy a Barcelona.", "{|Jo }vaig a Barcelona."),
            ex("ca-a1-107", "Vamos al mercado.", "{|Nosaltres }anem al mercat."),
            ex("ca-a1-108", "¿Adónde vas?", "On vas?", "On vas tu?"),
            ex("ca-a1-109", "Van a la escuela en autobús.", "{|Ells |Elles }van a l'escola amb autobús.", "{|Ells |Elles }van a l'escola en autobús."),
            ex("ca-a1-110", "Vengo del mercado.", "{|Jo }vinc del mercat."),
            ex("ca-a1-111", "¿Qué haces?", "Què fas?", "Què fas tu?"),
            ex("ca-a1-112", "Hacemos la cena.", "{|Nosaltres }fem el sopar."),
            ex("ca-a1-113", "Hoy hace sol.", "Avui fa sol.", "Fa sol avui."),
            ex("ca-a1-114", "Hace mucho frío.", "Fa molt de fred.", "Fa molt fred."),
            ex("ca-a1-115", "Quiero comer.", "{|Jo }vull menjar."),
            ex("ca-a1-116", "¿Qué quieres?", "Què vols?", "Què vols tu?"),
            ex("ca-a1-117", "Queremos dos cervezas, por favor.", "{|Nosaltres }volem dues cerveses, si us plau."),
            ex("ca-a1-118", "¿Puedo entrar?", "Puc entrar?"),
            ex("ca-a1-119", "No puedes aparcar aquí.", "{|Tu }no pots aparcar aquí."),
            ex("ca-a1-120", "¿Podéis venir mañana?", "Podeu venir demà?", "Vosaltres podeu venir demà?"),
        ),
    ),
    // Lessons 15 and 16 were added later. They come after anar, poder and the present tense, which directions need.
    Lesson(
        id = "ca-a1-lesson-15",
        title = "Tu calle y los servicios del barrio",
        level = "A1",
        category = TOWN,
        explanation = """
            Describe tu calle y los lugares que tienes cerca.

            ## En la calle
            - **el carrer**: la calle (¡masculino!)
            - **l'avinguda**: la avenida
            - **la plaça**: la plaza
            - **la vorera**: la acera
            - **la cantonada**: la esquina
            - **el semàfor**: el semáforo
            - **el pas de vianants** o **el pas zebra**: el paso de peatones
            - **el fanal**: la farola
            - **la paperera**: la papelera
            - **la font**: la fuente
            - **la parada d'autobús**: la parada de autobús
            - **el barri**: el barrio

            ## Tiendas y servicios
            - **la botiga**: la tienda
            - **el supermercat**: el supermercado
            - **el forn** o **la fleca**: la panadería
            - **la farmàcia**: la farmacia
            - **el mercat**: el mercado
            - **el banc**: el banco
            - **el caixer** o **el caixer automàtic**: el cajero automático
            - **Correus**: Correos (normalmente sin artículo)
            - **la biblioteca**: la biblioteca
            - **l'ajuntament**: el ayuntamiento
            - **l'hospital**: el hospital

            ## El forn
            **El forn** es el horno, pero también la panadería: **Vaig al forn a comprar pa.**

            ## Describir una calle
            |             masc.      fem.
            | tranquilo   tranquil   tranquil·la
            | ruidoso     sorollós   sorollosa
            | ancho       ample      ampla
            | estrecho    estret     estreta
            | limpio      net        neta
            | sucio       brut       bruta

            ## Lo que hay
            Usa **hi ha** para lo que encuentras en una calle:
            - **Al meu carrer hi ha** una farmàcia. En mi calle hay una farmacia.
            - **No hi ha** supermercat. No hay supermercado.

            ## Cerca o lejos
            - **a prop (de)**: cerca (de)
            - **lluny (de)**: lejos (de)
            - **a prop d'aquí**: cerca de aquí
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-211", "Hay una farmacia en mi calle.", "Al meu carrer hi ha una farmàcia.", "Hi ha una farmàcia al meu carrer."),
            ex("ca-a1-212", "Mi calle es muy tranquila.", "El meu carrer és molt tranquil."),
            ex("ca-a1-213", "La avenida es ancha y ruidosa.", "L'avinguda és ampla i sorollosa."),
            ex("ca-a1-214", "Hay un semáforo en la esquina.", "Hi ha un semàfor a la cantonada.", "A la cantonada hi ha un semàfor."),
            ex("ca-a1-215", "El semáforo está en rojo.", "El semàfor està {en vermell|vermell}.", "El semàfor és vermell."),
            ex("ca-a1-216", "La parada del autobús está delante de la panadería.", "La parada {d'autobús|de l'autobús} és davant {del forn|de la fleca}."),
            ex("ca-a1-217", "¿Hay un cajero cerca de aquí?", "Hi ha un caixer{| automàtic} {a prop d'aquí|per aquí}?"),
            ex("ca-a1-218", "No hay supermercado en mi barrio.", "Al meu barri no hi ha {|cap }supermercat.", "No hi ha {|cap }supermercat al meu barri."),
            ex("ca-a1-219", "El banco está al lado de Correos.", "El banc és al costat de {Correus|l'oficina de Correus}."),
            ex("ca-a1-220", "Hay un banco y una fuente en la plaza.", "A la plaça hi ha un banc i una font.", "Hi ha un banc i una font a la plaça."),
            ex("ca-a1-221", "Hay un paso de peatones delante de la escuela.", "Hi ha un pas {de vianants|zebra} davant de l'escola.", "Davant de l'escola hi ha un pas {de vianants|zebra}."),
            ex("ca-a1-222", "El mercado cierra los lunes.", "El mercat tanca els dilluns.", "El mercat tanca el dilluns."),
            ex("ca-a1-223", "La acera es muy estrecha.", "La vorera és molt estreta."),
            ex("ca-a1-224", "Hay una papelera al lado de la farola.", "Hi ha una paperera al costat del fanal.", "Al costat del fanal hi ha una paperera."),
            ex("ca-a1-225", "El hospital está lejos de aquí.", "L'hospital {és|està} lluny d'aquí."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-16",
        title = "Preguntar e indicar el camino",
        level = "A1",
        category = TOWN,
        explanation = """
            Pregunta por un sitio y explica cómo llegar.

            ## Preguntar el camino
            - **Perdoni, on és** l'estació? Perdone, ¿dónde está la estación?
            - **Com puc anar a** la platja? ¿Cómo puedo ir a la playa?
            - **Hi ha** una farmàcia **per aquí**? ¿Hay una farmacia por aquí?
            - **És lluny?** ¿Está lejos?

            ## A qué distancia está
            - **És a prop.** Está cerca.
            - **És a cinc minuts a peu.** Está a cinco minutos a pie.

            ## Indicaciones en presente
            La forma más fácil de indicar el camino es el presente:
            - **Vas tot recte.** Vas todo recto. (también se dice mucho **tot dret**)
            - **Agafes** el primer carrer. Coges la primera calle.
            - **Gires a la dreta.** Giras a la derecha.
            - **Travesses** la plaça. Cruzas la plaza.
            - **Segueixes** o **continues fins al** semàfor. Sigues hasta el semáforo.

            ## Izquierda y derecha
            **a la dreta** o **a mà dreta**: a la derecha
            **a l'esquerra** o **a mà esquerra**: a la izquierda

            ## También oirás el imperativo
            |             tu          vostè
            | girar       gira        giri
            | agafar      agafa       agafi
            | travessar   travessa    travessi
            | seguir      segueix     segueixi
            | continuar   continua    continuï
            | anar        ves         vagi

            ## Lugares útiles
            - **al final del carrer**: al final de la calle
            - **a la cantonada**: en la esquina
            - **davant de**: delante de, enfrente de
            - **l'església**: la iglesia, **el museu**: el museo, **l'estació**: la estación
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-226", "Perdone, ¿hay una farmacia cerca de aquí?", "Perdoni, hi ha una farmàcia {a prop d'aquí|per aquí}?"),
            ex("ca-a1-227", "¿Cómo puedo ir a la estación?", "Com {puc anar|puc arribar|vaig} a l'estació?"),
            ex("ca-a1-228", "¿Está lejos?", "És lluny?", "Està lluny?"),
            ex("ca-a1-229", "No, está muy cerca.", "No, {és|està} molt a prop."),
            ex("ca-a1-230", "Está a cinco minutos a pie.", "{És|Està} a cinc minuts {a peu|caminant}."),
            ex("ca-a1-231", "Vas todo recto.", "{|Tu }vas tot {recte|dret}.", "{Ves|Vés} tot {recte|dret}."),
            ex("ca-a1-232", "Coges la segunda calle a la izquierda.", "{Agafes|Agafa} el segon carrer a {l'esquerra|mà esquerra}."),
            ex("ca-a1-233", "Giras a la derecha en el semáforo.", "{Gires|Gira} a {la dreta|mà dreta} al semàfor.", "Al semàfor, {gires|gira} a {la dreta|mà dreta}."),
            ex("ca-a1-234", "Usted cruza la plaza.", "{|Vostè }travessa la plaça.", "Travessi la plaça."),
            ex("ca-a1-235", "Usted sigue hasta el final de la calle.", "{|Vostè }{segueix|continua} fins al final del carrer.", "{Segueixi|Continuï} fins al final del carrer."),
            ex("ca-a1-236", "Gire a la izquierda en la esquina.", "Giri a {l'esquerra|mà esquerra} a la cantonada.", "A la cantonada, giri a {l'esquerra|mà esquerra}."),
            ex("ca-a1-237", "Coge la primera calle a la derecha.", "Agafa el primer carrer a {la dreta|mà dreta}."),
            ex("ca-a1-238", "El banco está enfrente de la iglesia.", "El banc és {davant|al davant} de l'església."),
            ex("ca-a1-239", "El museo está al final de esta calle.", "El museu és al final d'aquest carrer."),
            ex("ca-a1-240", "Ve hasta la plaza y gira a la izquierda.", "{Ves|Vés} fins a la plaça i gira a {l'esquerra|mà esquerra}."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-09",
        title = "Números, días y la hora",
        level = "A1",
        category = NUMBERS,
        explanation = """
            ## Números
            | 1 un/una   2 dos/dues   3 tres     4 quatre
            | 5 cinc     6 sis        7 set      8 vuit
            | 9 nou      10 deu       11 onze    12 dotze
            | 13 tretze  14 catorze   15 quinze  16 setze
            | 17 disset  18 divuit    19 dinou   20 vint

            Después vienen **vint-i-un**, **trenta**, **quaranta**, **cinquanta**, **cent**.

            ## Uno y dos tienen femenino
            - **un** llibre, **una** casa
            - **dos** llibres, **dues** cases

            ## Los días
            **dilluns** (lunes), **dimarts** (martes), **dimecres** (miércoles), **dijous** (jueves), **divendres** (viernes), **dissabte** (sábado), **diumenge** (domingo)

            ## Decir la hora
            - **Quina hora és?** ¿Qué hora es?
            - **És la una.** Es la una.
            - **Són les tres.** Son las tres.
            - **A les cinc.** A las cinco.

            ## Y media
            El catalán cuenta los cuartos hacia la hora siguiente:
            - **Dos quarts de quatre.** Las tres y media (literalmente "dos cuartos de cuatro").

            ## Partes del día
            **al matí** (por la mañana), **a la tarda** (por la tarde), **a la nit** (por la noche)
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-121", "¿Qué hora es?", "Quina hora és?", "Quina hora és ara?"),
            ex("ca-a1-122", "Es la una.", "És la una."),
            ex("ca-a1-123", "Son las tres.", "Són les tres."),
            ex("ca-a1-124", "Son las tres y media.", "Són dos quarts de quatre."),
            ex("ca-a1-125", "La clase empieza a las cinco.", "La classe comença a les cinc."),
            ex("ca-a1-126", "Tengo dos casas y dos coches.", "{|Jo }tinc dues cases i dos cotxes."),
            ex("ca-a1-127", "Hoy es lunes.", "Avui és dilluns."),
            ex("ca-a1-128", "Mañana es sábado.", "Demà és dissabte."),
            ex("ca-a1-129", "Trabajamos de lunes a viernes.", "{|Nosaltres }treballem de dilluns a divendres."),
            ex("ca-a1-130", "Tengo treinta y un años.", "{|Jo }tinc trenta-un anys."),
            ex("ca-a1-131", "Hay doce personas.", "Hi ha dotze persones."),
            ex("ca-a1-132", "Por la mañana, bebo un café.", "Al matí, {|jo }bec un cafè."),
            ex("ca-a1-133", "Por la noche, vemos la televisión.", "A la nit, {|nosaltres }mirem la televisió.", "A la nit, {|nosaltres }veiem la televisió."),
            ex("ca-a1-134", "La tienda cierra los domingos.", "La botiga tanca els diumenges.", "La botiga tanca el diumenge."),
            ex("ca-a1-135", "Cuesta quince euros.", "Costa quinze euros."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-10",
        title = "Hacer preguntas",
        level = "A1",
        category = COMMUNICATION,
        explanation = """
            Las preguntas son fáciles de formar, porque el orden de las palabras suele ser el mismo.

            ## Preguntas de sí o no
            Basta con subir la entonación al final. Por escrito, el catalán solo usa el signo de interrogación final:
            - **Parles anglès?** ¿Hablas inglés?

            ## Palabras interrogativas
            - **Què?** ¿Qué?
            - **Qui?** ¿Quién?
            - **On?** ¿Dónde?
            - **Quan?** ¿Cuándo?
            - **Com?** ¿Cómo?
            - **Per què?** ¿Por qué?
            - **Quin/quina?** ¿Cuál? ¿Qué...?
            - **Quant/quanta/quants/quantes?** ¿Cuánto/cuánta/cuántos/cuántas?

            ## Qué + sustantivo
            Delante de un sustantivo, "qué" se dice **quin** o **quina**:
            - **Quin** llibre vols? ¿Qué libro quieres?
            - **Quina** hora és? ¿Qué hora es?

            ## Por qué y porque
            Igual que en español: **per què** en dos palabras para preguntar, y **perquè** en una para responder.
            - **Per què** estudies català? **Perquè** vull viure aquí.

            ## Quant concuerda con el sustantivo
            - **Quants** germans tens? (masculino plural)
            - **Quantes** germanes tens? (femenino plural)

            ## Frases útiles
            - **Quant costa?** ¿Cuánto cuesta?
            - **A quina hora?** ¿A qué hora?
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-136", "¿Quién es?", "Qui és?"),
            ex("ca-a1-137", "¿Qué es esto?", "Què és això?"),
            ex("ca-a1-138", "¿Dónde está el lavabo?", "On és el lavabo?"),
            ex("ca-a1-139", "¿Cuándo llega el tren?", "Quan arriba el tren?"),
            ex("ca-a1-140", "¿Cómo se dice esto en catalán?", "Com es diu això en català?"),
            ex("ca-a1-141", "¿Por qué estudias catalán?", "Per què estudies català?"),
            ex("ca-a1-142", "Porque quiero vivir aquí.", "Perquè {|jo }vull viure aquí."),
            ex("ca-a1-143", "¿Cuánto cuesta?", "Quant costa?"),
            ex("ca-a1-144", "¿A qué hora abre la tienda?", "A quina hora obre la botiga?"),
            ex("ca-a1-145", "¿Cuántos hermanos tienes?", "Quants germans tens?"),
            ex("ca-a1-146", "¿Cuántas hermanas tiene ella?", "Quantes germanes té?", "Quantes germanes té ella?"),
            ex("ca-a1-147", "¿Qué libro quieres?", "Quin llibre vols?"),
            ex("ca-a1-148", "¿Qué casa es la tuya?", "Quina casa és la teva?"),
            ex("ca-a1-149", "¿Habláis castellano?", "Parleu castellà?", "Parleu espanyol?", "Vosaltres parleu castellà?"),
            ex("ca-a1-150", "¿Con quién vives?", "Amb qui vius?"),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-11",
        title = "La familia y los posesivos",
        level = "A1",
        category = NOUNS,
        explanation = """
            A diferencia del español, los posesivos catalanes suelen ir con el artículo: "mi madre" es **la meva mare**.

            ## Formas
            |                  masc.       fem.
            | mi               el meu      la meva
            | tu               el teu      la teva
            | su (de él/ella)  el seu      la seva
            | nuestro          el nostre   la nostra
            | vuestro          el vostre   la vostra
            | su (de ellos)    el seu      la seva

            ## Plurales
            - els meus, les meves
            - els teus, les teves
            - els seus, les seves
            - els nostres, les nostres
            - els vostres, les vostres

            ## Concordancia
            El posesivo concuerda con lo que se posee, no con el poseedor:
            - **la meva** mare, **el meu** pare

            ## La familia
            - **la mare, el pare**: la madre, el padre
            - **el germà, la germana**: el hermano, la hermana
            - **el fill, la filla**: el hijo, la hija
            - **l'avi, l'àvia**: el abuelo, la abuela
            - **l'oncle, la tia**: el tío, la tía
            - **el cosí, la cosina**: el primo, la prima
            - **el marit, la dona**: el marido, la mujer
            - **els pares**: los padres
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-151", "Mi madre es de Tarragona.", "La meva mare és de Tarragona."),
            ex("ca-a1-152", "Mi padre trabaja en un banco.", "El meu pare treballa en un banc.", "El meu pare treballa a un banc."),
            ex("ca-a1-153", "Tu hermano es muy alto.", "El teu germà és molt alt."),
            ex("ca-a1-154", "Tus hermanas son simpáticas.", "Les teves germanes són simpàtiques."),
            ex("ca-a1-155", "Su hija vive en París.", "La seva filla viu a París."),
            ex("ca-a1-156", "Su hijo tiene seis años.", "El seu fill té sis anys."),
            ex("ca-a1-157", "Nuestra casa es pequeña.", "La nostra casa és petita."),
            ex("ca-a1-158", "Nuestro abuelo tiene ochenta años.", "El nostre avi té vuitanta anys."),
            ex("ca-a1-159", "Vuestros padres están en casa.", "Els vostres pares són a casa.", "Els vostres pares estan a casa."),
            ex("ca-a1-160", "Mis abuelos viven en un pueblo.", "Els meus avis viuen en un poble.", "Els meus avis viuen a un poble."),
            ex("ca-a1-161", "Mi abuela cocina muy bien.", "La meva àvia cuina molt bé."),
            ex("ca-a1-162", "Tengo un tío y una tía en Reus.", "{|Jo }tinc un oncle i una tia a Reus."),
            ex("ca-a1-163", "Mi prima tiene un perro.", "La meva cosina té un gos."),
            ex("ca-a1-164", "Su marido es médico.", "El seu marit és metge."),
            ex("ca-a1-165", "Estos son mis hijos.", "Aquests són els meus fills."),
        ),
    ),
    Lesson(
        id = "ca-a1-lesson-12",
        title = "Agradar y la negación",
        level = "A1",
        category = COMMUNICATION,
        explanation = """
            Habla de lo que te gusta y aprende a decir que no.

            ## Agradar
            **Agradar** funciona como "gustar": lo que gusta es el sujeto, y el verbo concuerda con ello.
            - **M'agrada** el cafè. Me gusta el café.
            - **M'agraden** els gossos. Me gustan los perros.
            - **M'agrada** llegir. Me gusta leer.

            ## Los pronombres
            | m'agrada   me gusta
            | t'agrada   te gusta
            | li agrada  le gusta
            | ens agrada nos gusta
            | us agrada  os gusta
            | els agrada les gusta

            ## La negación
            Pon **no** delante del verbo:
            - **No** parlo rus. No hablo ruso.
            - **No m'agrada** el te. No me gusta el té.

            En catalán central puedes oír **pas** para reforzar: **No** ho sé **pas**.

            ## Otras palabras negativas
            - **res**: nada: **No** vull **res**.
            - **ningú**: nadie: **No** hi ha **ningú**.
            - **mai**: nunca: **No** bec **mai** vi.
            - **tampoc**: tampoco: **Jo tampoc**.

            ## Cuidado: no ho sé
            "No lo sé" es **No ho sé**: cuando "lo" se refiere a una idea o a una frase, y no a una cosa concreta, el catalán usa **ho**.
        """.trimIndent(),
        exercises = listOf(
            ex("ca-a1-166", "Me gusta el café.", "M'agrada el cafè."),
            ex("ca-a1-167", "Me gustan los perros.", "M'agraden els gossos."),
            ex("ca-a1-168", "Me gusta leer.", "M'agrada llegir."),
            ex("ca-a1-169", "¿Te gusta el fútbol?", "T'agrada el futbol?"),
            ex("ca-a1-170", "A ella le gustan los gatos.", "Li agraden els gats.", "A ella li agraden els gats."),
            ex("ca-a1-171", "Nos gusta la playa.", "Ens agrada la platja."),
            ex("ca-a1-172", "¿Os gusta este restaurante?", "Us agrada aquest restaurant?"),
            ex("ca-a1-173", "Les gusta viajar.", "Els agrada viatjar.", "A ells els agrada viatjar.", "A elles els agrada viatjar."),
            ex("ca-a1-174", "No hablo ruso.", "{|Jo }no parlo rus."),
            ex("ca-a1-175", "No me gusta el té.", "No m'agrada el te."),
            ex("ca-a1-176", "No quiero nada.", "{|Jo }no vull res."),
            ex("ca-a1-177", "Aquí no hay nadie.", "Aquí no hi ha ningú.", "No hi ha ningú aquí."),
            ex("ca-a1-178", "Nunca bebo vino.", "{|Jo }no bec mai vi.", "{|Jo }mai no bec vi.", "{|Jo }no bec vi mai."),
            ex("ca-a1-179", "No lo sé.", "{|Jo }no ho sé."),
            ex("ca-a1-180", "Yo tampoco.", "Jo tampoc."),
        ),
    ),
)
