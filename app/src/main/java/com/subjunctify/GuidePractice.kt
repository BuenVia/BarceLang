package com.subjunctify

// The Grammar Guide's practice sentences, ported from the sibling web project
// (../catalan/src/guides/practice). Each guide has one list per CEFR level, grouped by the section of
// the guide it practises (its `concept`); each concept is practised as its own fixed set. A sentence is s(spanish, pattern, alsoAccepted...), where
// `pattern` and `alsoAccepted` work as in Exercise, so {a|b} marks interchangeable wording.
//
// The sentences' IDs come from their position (see Guides.kt), as in the web app. They aren't in
// spaced repetition, so nothing saved refers to them yet.

class GuideSentence(val spanish: String, val pattern: String, val alsoAccepted: List<String>)

/** [heading] is how the guide's heading (### or ####) for the section the concept practises starts, within its level. */
class GuideTopic(val concept: String, val heading: String, val sentences: List<GuideSentence>)

private fun s(spanish: String, pattern: String, vararg alsoAccepted: String) =
    GuideSentence(spanish, pattern, alsoAccepted.toList())

// ----------------------------------------------------------------------------------------------
// Nouns and articles.

private val nounsA1 = listOf(
    GuideTopic(
        concept = "Gender of nouns",
        heading = "1. Gender of Nouns",
        sentences = listOf(
            // masculine: consonant, -o, -e, -u
            s("El gato es negro.", "El gat és negre."),
            s("El libro está en la mesa.", "El llibre {és|està} {a|sobre} la taula."),
            s("El hierro es un metal.", "El ferro és un metall."),
            // feminine: -a
            s("La gata duerme en el sofá.", "La gata dorm al sofà."),
            s("La casa es muy grande.", "La casa és molt gran."),
            s("La mesa es de madera.", "La taula és de fusta."),
            // exceptions
            s("El día es muy largo.", "El dia és molt llarg."),
            s("Tengo un problema.", "Tinc un problema."),
            s("¿Dónde está el mapa?", "On {és|està} el mapa?"),
            s("Me duele la mano.", "Em fa mal la mà."),
            s("La noche es fría.", "La nit és freda."),
            s("La foto es muy bonita.", "La foto és molt bonica."),
            s("Su moto (de él) es nueva.", "La seva moto és nova."),
        ),
    ),
    GuideTopic(
        concept = "Plurals",
        heading = "2. Number: Forming Plurals",
        sentences = listOf(
            // add -s
            s("Tengo dos gatos.", "Tinc dos gats."),
            s("Los libros son nuevos.", "Els llibres són nous."),
            s("Hay tres coches en la calle.", "Hi ha tres cotxes al carrer."),
            s("Las noches son frías.", "Les nits són fredes."),
            // -a to -es
            s("Las casas son blancas.", "Les cases són blanques."),
            s("Las mesas están en la cocina.", "Les taules {són|estan} a la cuina."),
            s("Los días son largos en verano.", "Els dies són llargs a l'estiu."),
            s("Los problemas son difíciles.", "Els problemes són difícils."),
            s("Me gustan los mapas.", "M'agraden els mapes."),
        ),
    ),
    GuideTopic(
        concept = "Indefinite articles",
        heading = "3. Indefinite Articles",
        sentences = listOf(
            // un
            s("Tengo un coche.", "Tinc un cotxe."),
            s("Quiero un café.", "Vull un cafè."),
            s("Hay un perro en el jardín.", "Hi ha un gos al jardí."),
            // una
            s("Necesito una silla.", "Necessito una cadira."),
            s("Vivo en una casa pequeña.", "Visc {en|a} una casa petita."),
            s("Tengo una pregunta.", "Tinc una pregunta."),
            // uns
            s("Compro unos libros.", "Compro uns llibres."),
            s("Hay unos niños en el parque.", "Hi ha uns nens al parc."),
            s("Tengo unos amigos en Girona.", "Tinc uns amics a Girona."),
            // unes
            s("Hay unas sillas en la terraza.", "Hi ha unes cadires a la terrassa."),
            s("Compro unas manzanas.", "Compro unes pomes."),
            s("Tengo unas preguntas.", "Tinc unes preguntes."),
        ),
    ),
    GuideTopic(
        concept = "Definite articles",
        heading = "4. Definite Articles",
        sentences = listOf(
            // el
            s("El niño juega.", "El nen juga."),
            s("El coche es rojo.", "El cotxe és vermell."),
            // la
            s("La niña lee.", "La nena llegeix."),
            s("La puerta está abierta.", "La porta està oberta."),
            // els
            s("Los niños están en la escuela.", "Els nens {són|estan} a l'escola."),
            s("Los perros duermen.", "Els gossos dormen."),
            // les
            s("Las niñas cantan.", "Les nenes canten."),
            s("Las llaves están aquí.", "Les claus {són|estan} aquí."),
        ),
    ),
    GuideTopic(
        concept = "The apostrophe rule",
        heading = "The Apostrophe Rule",
        sentences = listOf(
            // l' before a vowel or h
            s("El hombre es alto.", "L'home és alt."),
            s("El árbol es muy alto.", "L'arbre és molt alt."),
            s("El hotel está en el centro.", "L'hotel {és|està} al centre."),
            s("La escuela está cerca.", "L'escola {és|està} a prop."),
            s("El agua está fría.", "L'aigua està freda."),
            s("La isla es muy bonita.", "L'illa és molt bonica."),
            // la before an unstressed i or u
            s("La historia es interesante.", "La història és interessant."),
            s("La unidad tres es fácil.", "La unitat tres és fàcil."),
            s("La universidad es muy grande.", "La universitat és molt gran."),
            s("La idea es buena.", "La idea és bona."),
        ),
    ),
)

private val nounsA2 = listOf(
    GuideTopic(
        concept = "Contractions",
        heading = "1. Preposition + Article Contractions",
        sentences = listOf(
            // al, als
            s("Voy al mercado.", "Vaig al mercat."),
            s("Vamos al cine.", "Anem al {cinema|cine}."),
            s("Doy el libro al niño.", "Dono el llibre al nen."),
            s("Escribo a los abuelos.", "Escric als avis."),
            s("Hablo a los alumnos.", "Parlo als alumnes."),
            // del, dels
            s("Es el coche del profesor.", "És el cotxe del professor."),
            s("Vengo del mercado.", "Vinc del mercat."),
            s("Es el libro de los profesores.", "És el llibre dels professors."),
            s("La casa de los vecinos es grande.", "La casa dels veïns és gran."),
            // pel, pels
            s("Paseamos por el parque.", "Passegem pel parc."),
            s("Gracias por el regalo.", "Gràcies pel regal."),
            s("Caminamos por los campos.", "Caminem pels camps."),
            s("Pasamos por los pueblos.", "Passem pels pobles."),
            // no contraction with la, les
            s("Voy a la playa.", "Vaig a la platja."),
            s("Vengo de la playa.", "Vinc de la platja."),
            s("Paseamos por la ciudad.", "Passegem per la ciutat."),
            // the apostrophe wins
            s("Voy al hospital.", "Vaig a l'hospital."),
            s("Es el sombrero del hombre.", "És el barret de l'home."),
            s("Vamos al aeropuerto.", "Anem a l'aeroport."),
            s("Pasamos por el hospital.", "Passem per l'hospital."),
        ),
    ),
    GuideTopic(
        concept = "Spelling changes in plurals",
        heading = "2. Spelling Changes in Plurals and Feminines",
        sentences = listOf(
            // -ca to -ques
            s("Las vacas comen hierba.", "Les vaques mengen herba."),
            s("Las barcas están en el puerto.", "Les barques {són|estan} al port."),
            s("Las bibliotecas están cerradas.", "Les biblioteques estan tancades."),
            // -ga to -gues
            s("Mis amigas viven en Girona.", "Les meves amigues viuen a Girona."),
            s("Las mangas son largas.", "Les mànigues són llargues."),
            // -gua to -gües
            s("Las aguas del río están frías.", "Les aigües del riu estan fredes."),
            // -ça to -ces
            s("Las plazas de la ciudad son bonitas.", "Les places de la ciutat són boniques."),
            // -ja to -ges
            s("Las playas están llenas.", "Les platges estan plenes."),
            s("Compro unas naranjas.", "Compro unes taronges."),
        ),
    ),
    GuideTopic(
        concept = "More plural rules",
        heading = "3. Additional Plural Rules",
        sentences = listOf(
            // stressed vowel: -ns
            s("Compro dos panes.", "Compro dos pans."),
            s("Los caminos son estrechos.", "Els camins són estrets."),
            s("Los pantalones son azules.", "Els pantalons són blaus."),
            s("Los jardines son bonitos.", "Els jardins són bonics."),
            // -s, -ç, -x, -ix, -tx: -os
            s("Tengo dos perros.", "Tinc dos gossos."),
            s("Me duelen los brazos.", "Em fan mal els braços."),
            s("Hay muchos peces en el río.", "Hi ha molts peixos al riu."),
            s("Los despachos están arriba.", "Els despatxos {són|estan} a dalt."),
            s("Hay doce meses.", "Hi ha dotze mesos."),
            s("Los autobuses llegan tarde.", "Els autobusos arriben tard."),
            // -sc, -st, -xt: -s or -os
            s("Los bosques son verdes.", "Els {boscos|boscs} són verds."),
            s("Leo los textos.", "Llegeixo els {textos|texts}."),
        ),
    ),
    GuideTopic(
        concept = "Irregular gender pairs",
        heading = "4. Irregular Gender Pairs",
        sentences = listOf(
            s("El hombre y la mujer hablan.", "L'home i la dona parlen."),
            s("Hay tres mujeres.", "Hi ha tres dones."),
            s("El caballo y la yegua corren.", "El cavall i l'euga corren."),
            s("Mi yerno y mi nuera viven en Reus.", "El meu gendre i la meva {jove|nora} viuen a Reus."),
            s("El actor y la actriz son famosos.", "L'actor i l'actriu són famosos."),
            s("Ella es actriz.", "Ella és actriu."),
            s("El príncipe y la princesa viven en el palacio.", "El príncep i la princesa viuen al palau."),
        ),
    ),
)

private val nounsB1 = listOf(
    GuideTopic(
        concept = "The personal article",
        heading = "1. The Personal Article",
        sentences = listOf(
            // en, l' (masculine)
            s("Marc viene mañana.", "{En|El} Marc ve demà."),
            s("Albert es médico.", "L'Albert és metge."),
            s("Hablo con Jordi.", "Parlo amb {en|el} Jordi."),
            // la, l' (feminine)
            s("María estudia derecho.", "La Maria estudia dret."),
            s("Anna e Isabel son hermanas.", "L'Anna i la Isabel són germanes."),
            s("Esta es la casa de Laura.", "Aquesta és la casa de la Laura."),
            s("Llamo a Núria.", "Truco a la Núria."),
            s("Oriol y Eva están en casa.", "L'Oriol i l'Eva {són|estan} a casa."),
            // no article
            s("¡Hola, Marc!", "Hola, Marc!"),
            s("Ramon Llull escribió muchos libros.", "Ramon Llull va escriure molts llibres."),
        ),
    ),
    GuideTopic(
        concept = "The neuter article",
        heading = "2. The Neuter Article",
        sentences = listOf(
            s("Lo mejor de todo es que vendrás.", "El millor de tot és que vindràs."),
            s("No sabes lo que pasó ayer.", "No saps el que va passar ahir."),
            s("Me gusta lo dulce.", "M'agrada el dolç."),
            s("Lo peor es el tiempo.", "El pitjor és el temps."),
            s("Lo importante es participar.", "L'important és participar."),
            s("Lo más difícil es empezar.", "El més difícil és començar."),
        ),
    ),
    GuideTopic(
        concept = "Nouns that change meaning with gender",
        heading = "3. Nouns That Change Meaning According to Gender",
        sentences = listOf(
            // el clau, la clau
            s("Necesito un clavo para el cuadro.", "Necessito un clau per al quadre."),
            s("¿Dónde está la llave?", "On {és|està} la clau?"),
            // el llum, la llum
            s("Enciende la lámpara.", "Encén el llum."),
            s("Me gusta la luz del sol.", "M'agrada la llum del sol."),
            // el terra, la terra
            s("El suelo está mojado.", "El terra està mullat."),
            s("La tierra es muy fértil.", "La terra és molt fèrtil."),
            // el son, la salut, la fi
            s("Tengo sueño.", "Tinc son."),
            s("La salud es lo más importante.", "La salut és el més important."),
            s("El final de la película es triste.", "La fi de la pel·lícula és trista.", "El final de la pel·lícula és trist."),
            // el pols, la pols
            s("Hay mucho polvo en la mesa.", "Hi ha molta pols a la taula."),
            s("El médico me toma el pulso.", "El metge em pren el pols."),
            // el canal, el cometa, la cometa, la vall
            s("Me gusta este canal de televisión.", "M'agrada aquest canal de televisió."),
            s("Los niños juegan con la cometa.", "Els nens juguen amb la cometa."),
            s("Veo un cometa en el cielo.", "Veig un cometa al cel."),
            s("Vivimos en un valle.", "Vivim {en|a} una vall."),
        ),
    ),
    GuideTopic(
        concept = "Ambiguous and epicene nouns",
        heading = "4. Nouns of Ambiguous or Epicene Gender",
        sentences = listOf(
            s("Me gusta mucho el mar.", "M'agrada molt {el|la} mar."),
            s("El azúcar está en el armario.", "El sucre {és|està} a l'armari."),
            s("Él es una buena persona.", "Ell és una bona persona."),
            s("La víctima es un hombre joven.", "La víctima és un home jove."),
            s("Ella es el personaje principal.", "Ella és el personatge principal."),
            s("Hemos visto una ballena macho.", "Hem vist una balena mascle."),
        ),
    ),
    GuideTopic(
        concept = "When to omit articles",
        heading = "5. When to Omit Articles",
        sentences = listOf(
            // professions after ser
            s("Soy ingeniero.", "{Soc|Sóc} enginyer."),
            s("Es un buen ingeniero.", "És un bon enginyer."),
            s("Mi madre es profesora.", "La meva mare és professora."),
            s("Ella es una profesora excelente.", "Ella és una professora excel·lent."),
            // uncountable nouns
            s("¿Bebes leche? Sí, bebo.", "Beus llet? Sí, en bec."),
            // transport and manner
            s("Voy en coche.", "Vaig en cotxe."),
            s("Vamos a pie.", "Anem a peu."),
            s("Viajo en tren.", "Viatjo en tren."),
            s("Habla en voz baja.", "Parla en veu baixa."),
            // languages
            s("Hablo catalán e inglés.", "Parlo català i anglès."),
            s("Estudio alemán.", "Estudio alemany."),
            s("El catalán es una lengua románica.", "El català és una llengua romànica."),
            // days, habitually
            s("Los lunes trabajo.", "Els dilluns treballo."),
        ),
    ),
)

val nounsPractice: Map<String, List<GuideTopic>> =
    mapOf("A1" to nounsA1, "A2" to nounsA2, "B1" to nounsB1)

// ----------------------------------------------------------------------------------------------
// Pronouns.
//
// The guide uses the 2017 spellings (soc, vens), so those are the model answers, but the older
// ones (sóc, véns) are accepted too. Where Spanish "su" is ambiguous the prompt says whose it is.

private val pronounsA1 = listOf(
    GuideTopic(
        concept = "Subject pronouns",
        heading = "1. Subject Pronouns",
        sentences = listOf(
            // jo
            s("Yo soy de Barcelona.", "Jo {soc|sóc} de Barcelona."),
            s("Yo hablo catalán.", "Jo parlo català."),
            s("Yo vivo en Girona.", "Jo visc a Girona."),
            // tu
            s("Tú eres muy simpático.", "Tu ets molt simpàtic."),
            s("¿Tú trabajas aquí?", "Tu treballes aquí?", "Treballes tu aquí?"),
            s("Tú tienes un perro.", "Tu tens un gos."),
            // vostè
            s("¿Cómo está usted?", "Com està vostè?"),
            s("Usted habla muy bien.", "Vostè parla molt bé."),
            s("¿Usted es el profesor?", "Vostè és el professor?", "És vostè el professor?"),
            // ell
            s("Él es mi hermano.", "Ell és el meu germà."),
            s("Él trabaja en un banco.", "Ell treballa {en|a} un banc."),
            s("Él no come carne.", "Ell no menja carn."),
            // ella
            s("Ella habla francés.", "Ella parla francès."),
            s("Ella vive en Madrid.", "Ella viu a Madrid."),
            s("Él habla catalán, pero ella habla inglés.", "Ell parla català, però ella parla anglès."),
            // nosaltres
            s("Nosotros somos estudiantes.", "Nosaltres som estudiants."),
            s("Nosotros vivimos en Valencia.", "Nosaltres vivim a València."),
            s("Nosotras estamos cansadas.", "Nosaltres estem cansades."),
            // vosaltres
            s("Vosotros sois de Lleida.", "Vosaltres sou de Lleida."),
            s("¿Vosotras habláis catalán?", "Vosaltres parleu català?", "Parleu català, vosaltres?"),
            s("Vosotros trabajáis mucho.", "Vosaltres treballeu molt."),
            // vostès
            s("Ustedes son muy amables.", "Vostès són molt amables."),
            s("¿Ustedes quieren un café?", "Vostès volen un cafè?", "Volen un cafè, vostès?"),
            // ells
            s("Ellos son mis amigos.", "Ells són els meus amics."),
            s("Ellos viven en el centro.", "Ells viuen al centre."),
            // elles
            s("Ellas son de Tarragona.", "Elles són de Tarragona."),
            s("Ellas estudian medicina.", "Elles estudien medicina."),
        ),
    ),
    GuideTopic(
        concept = "Stressed pronouns",
        heading = "2. Stressed Pronouns after Prepositions",
        sentences = listOf(
            // mi
            s("Este regalo es para mí.", "Aquest regal és per a mi."),
            s("¿Vienes conmigo?", "{Vens|Véns} amb mi?"),
            s("Hablan de mí.", "Parlen de mi."),
            // tu
            s("Voy contigo.", "Vaig amb tu."),
            s("Esto es para ti.", "Això és per a tu."),
            s("Pienso en ti.", "Penso en tu."),
            // vostè
            s("Esta carta es para usted.", "Aquesta carta és per a vostè."),
            s("Quiero hablar con usted.", "Vull parlar amb vostè."),
            // ell
            s("Trabajo con él.", "Treballo amb ell."),
            s("El libro es de él.", "El llibre és d'ell."),
            // ella
            s("Ceno con ella.", "Sopo amb ella."),
            s("Las flores son para ella.", "Les flors són per a ella."),
            // si
            s("Siempre piensa en sí mismo.", "Sempre pensa en si mateix."),
            s("Ella habla de sí misma.", "Ella parla de si mateixa."),
            // nosaltres
            s("¿Vienes con nosotros?", "{Vens|Véns} amb nosaltres?"),
            s("La casa es para nosotros.", "La casa és per a nosaltres."),
            // vosaltres
            s("Vamos con vosotros.", "Anem amb vosaltres."),
            s("Este pastel es para vosotras.", "Aquest pastís és per a vosaltres."),
            // vostès
            s("Hablo con ustedes mañana.", "Parlo amb vostès demà."),
            s("Las entradas son para ustedes.", "Les entrades són per a vostès."),
            // ells
            s("Juego con ellos.", "Jugo amb ells."),
            s("Hablamos de ellos.", "Parlem d'ells."),
            // elles
            s("Salgo con ellas.", "Surto amb elles."),
            s("El regalo es para ellas.", "El regal és per a elles."),
        ),
    ),
    GuideTopic(
        concept = "Possessives",
        heading = "3. Possessive Pronouns and Determiners",
        sentences = listOf(
            // el meu
            s("Mi coche es rojo.", "El meu cotxe és vermell."),
            s("Mi casa es pequeña.", "La meva casa és petita."),
            s("Mis padres viven en Reus.", "Els meus pares viuen a Reus."),
            s("Mis llaves están aquí.", "Les meves claus {són|estan} aquí."),
            s("Mi madre es de Tarragona.", "La meva mare és de Tarragona.", "Ma mare és de Tarragona."),
            // el teu
            s("Tu hermano es muy alto.", "El teu germà és molt alt."),
            s("¿Dónde está tu maleta?", "On {és|està} la teva maleta?"),
            s("Tus amigos son simpáticos.", "Els teus amics són simpàtics."),
            s("Tus gafas son bonitas.", "Les teves ulleres són boniques."),
            // el seu (d'ell, d'ella)
            s("Su hijo (de ella) tiene seis años.", "El seu fill té sis anys."),
            s("Su hermana (de él) es médica.", "La seva germana és metgessa."),
            s("Sus libros (de él) están en la mesa.", "Els seus llibres {són|estan} {a|sobre} la taula."),
            s("Sus manos (de ella) están frías.", "Les seves mans estan fredes."),
            // el nostre
            s("Nuestro piso tiene tres habitaciones.", "El nostre pis té tres habitacions."),
            s("Nuestra ciudad es muy bonita.", "La nostra ciutat és molt bonica."),
            s("Nuestros hijos van a la escuela.", "Els nostres fills van a l'escola."),
            s("Nuestras vecinas son muy amables.", "Les nostres veïnes són molt amables."),
            // el vostre
            s("Vuestro perro es muy grande.", "El vostre gos és molt gran."),
            s("Vuestra profesora es de Vic.", "La vostra professora és de Vic."),
            s("Vuestros padres están en casa.", "Els vostres pares {són|estan} a casa."),
            s("Vuestras bicicletas son nuevas.", "Les vostres bicicletes són noves."),
            // el seu (d'ells, d'elles)
            s("Su casa (de ellos) es muy grande.", "La seva casa és molt gran."),
            s("Su coche (de ellos) es nuevo.", "El seu cotxe és nou."),
            s("Sus hijos (de ellas) estudian en Barcelona.", "Els seus fills estudien a Barcelona."),
            s("Sus maletas (de ellos) están en el coche.", "Les seves maletes {són|estan} al cotxe."),
            // as pronouns: el meu, el teu...
            s("Mi coche es rojo; el tuyo es azul.", "El meu cotxe és vermell; el teu és blau."),
            s("Estas llaves son las nuestras.", "Aquestes claus són les nostres."),
            s("Esta maleta es la mía.", "Aquesta maleta és {la |}meva."),
            s("¿Esta chaqueta es la tuya?", "Aquesta jaqueta és {la |}teva?"),
        ),
    ),
    GuideTopic(
        concept = "Demonstratives",
        heading = "4. Demonstrative Pronouns",
        sentences = listOf(
            // aquest
            s("Este jersey es muy caro.", "Aquest jersei és molt car."),
            s("Me gusta este libro.", "M'agrada aquest llibre."),
            // aquesta
            s("Esta casa es muy antigua.", "Aquesta casa és molt antiga."),
            s("Esta tarde voy al cine.", "Aquesta tarda vaig al {cinema|cine}."),
            // aquests
            s("Estos libros son míos.", "Aquests llibres són {meus|els meus}."),
            s("Estos chicos son mis primos.", "Aquests nois són els meus cosins."),
            // aquestes
            s("Estas flores son para ti.", "Aquestes flors són per a tu."),
            s("Estas manzanas están muy buenas.", "Aquestes pomes {són|estan} molt bones."),
            // aquell
            s("Aquel edificio es el ayuntamiento.", "Aquell edifici és l'ajuntament."),
            s("Me gusta este jersey, pero prefiero aquel.", "M'agrada aquest jersei, però prefereixo aquell."),
            s("¿Quién es ese hombre?", "Qui és aquell home?"),
            // aquella
            s("Aquella chica es mi hermana.", "Aquella noia és la meva germana."),
            s("¿Ves aquella montaña?", "Veus aquella muntanya?"),
            // aquells
            s("Aquellos árboles son muy altos.", "Aquells arbres són molt alts."),
            s("Esos niños juegan en el parque.", "Aquells nens juguen al parc."),
            // aquelles
            s("Aquellas casas son muy caras.", "Aquelles cases són molt cares."),
            s("¿Quiénes son esas mujeres?", "Qui són aquelles dones?"),
            // això
            s("¿Qué es esto?", "Què és això?"),
            s("Esto es muy difícil.", "Això és molt difícil."),
            // allò
            s("¿Qué es aquello?", "Què és allò?"),
            s("Aquello es una iglesia.", "Allò és una església."),
        ),
    ),
)

private val pronounsA2 = listOf(
    GuideTopic(
        concept = "Weak pronoun forms",
        heading = "1. How Weak Pronouns Change Shape",
        sentences = listOf(
            // reinforced: before a consonant
            s("Me ducho por la mañana.", "Em dutxo {al|pel} matí."),
            s("¿Cómo te llamas?", "Com et dius?"),
            // elided: before a vowel or h
            s("Me levanto a las siete.", "{M'aixeco|Em llevo} a les set."),
            s("¿A qué hora te levantas?", "A quina hora {t'aixeques|et lleves}?"),
            // full: after a consonant or -u
            s("Tengo que ducharme.", "{He|Haig} de dutxar-me.", "M'{he|haig} de dutxar."),
            s("Quiero levantarme temprano.", "Vull {aixecar|llevar}-me d'hora.", "Em vull {aixecar|llevar} d'hora."),
            s("¡Siéntate aquí!", "Asseu-te aquí!"),
            // reduced: after a vowel
            s("¡Dúchate ahora!", "Dutxa't ara!"),
            s("¡Levántate!", "{Aixeca't|Lleva't}!"),
            s("¡Lávate las manos!", "Renta't les mans!"),
        ),
    ),
    GuideTopic(
        concept = "Reflexive pronouns",
        heading = "2. Reflexive Pronouns",
        sentences = listOf(
            // em
            s("Me llamo Anna.", "Em dic Anna."),
            s("Me visto rápido.", "Em vesteixo {de pressa|ràpid}."),
            // et
            s("¿Te duchas por la noche?", "Et dutxes {a|per} la nit?"),
            s("Te peinas cada mañana.", "Et pentines cada matí."),
            // es
            s("Ella se afeita las piernas.", "Ella s'afaita les cames."),
            s("Él se llama Marc.", "{|Ell }es diu Marc."),
            s("Ellos se levantan tarde.", "{|Ells }{s'aixequen|es lleven} tard."),
            // ens
            s("Nos vemos mañana.", "Ens veiem demà."),
            s("Nos lavamos las manos.", "Ens rentem les mans."),
            // us
            s("¿A qué hora os levantáis?", "A quina hora {us aixequeu|us lleveu}?"),
            s("Tenéis que lavaros las manos.", "Heu de rentar-vos les mans.", "Us heu de rentar les mans."),
            s("¡Sentaos aquí!", "Asseieu-vos aquí!"),
        ),
    ),
    GuideTopic(
        concept = "Direct object pronouns",
        heading = "3. Direct Object Pronouns",
        sentences = listOf(
            // el, l", -lo, "l
            s("¿Conoces a mi hermano? Sí, lo conozco.", "Coneixes el meu germà? Sí, el conec."),
            s("¿Abres el libro? Sí, lo abro.", "Obres el llibre? Sí, l'obro."),
            s("¿Quieres el libro? Sí, quiero leerlo.", "Vols el llibre? Sí, vull llegir-lo.", "Vols el llibre? Sí, el vull llegir."),
            s("¡Cómpralo! (el libro)", "Compra'l!"),
            // la, l"
            s("¿Tienes la llave? Sí, la tengo.", "Tens la clau? Sí, la tinc."),
            s("¿Quieres ver la película? Sí, quiero verla.", "Vols veure la pel·lícula? Sí, vull veure-la.", "Vols veure la pel·lícula? Sí, la vull veure."),
            s("¿Utilizas la impresora? Sí, la utilizo.", "Utilitzes la impressora? Sí, la utilitzo."),
            s("¿Abres la ventana? Sí, la abro.", "Obres la finestra? Sí, l'obro."),
            // els, "ls
            s("¿Tienes los billetes? Sí, los tengo.", "Tens els bitllets? Sí, els tinc."),
            s("¡Cómpralos! (los libros)", "Compra'ls!"),
            // les
            s("¿Tienes las llaves? Sí, las tengo.", "Tens les claus? Sí, les tinc."),
            s("¿Quieres ver las fotos? Sí, quiero verlas.", "Vols veure les fotos? Sí, vull veure-les.", "Vols veure les fotos? Sí, les vull veure."),
            // em, et, ens, us
            s("Mi madre me llama cada día.", "La meva mare em {truca|telefona} cada dia."),
            s("Te quiero.", "T'estimo."),
            s("Él nos invita a cenar.", "Ell ens convida a sopar."),
            s("Os espero en la estación.", "Us espero a l'estació."),
        ),
    ),
    GuideTopic(
        concept = "Indirect object pronouns",
        heading = "4. Indirect Object Pronouns",
        sentences = listOf(
            // li
            s("Le doy el libro a María.", "Li dono el llibre a la Maria."),
            s("Le escribo una carta.", "Li escric una carta."),
            s("¿Le dices la verdad?", "Li dius la veritat?"),
            s("Tengo que decirle algo.", "{He|Haig} de dir-li {una|alguna} cosa.", "Li {he|haig} de dir {una|alguna} cosa."),
            // els, -los
            s("Les escribo un correo a mis padres.", "Els escric un correu als meus pares."),
            s("Les doy agua a los niños.", "Els dono aigua als nens."),
            s("Quiero preguntarles algo.", "Vull preguntar-los {una|alguna} cosa.", "Els vull preguntar {una|alguna} cosa."),
            // em, et, ens, us
            s("¿Me das tu número?", "Em dones el teu número?"),
            s("Te compro un helado.", "Et compro un gelat."),
            s("Nos explica la lección.", "Ens explica la lliçó."),
            s("Os traigo un regalo.", "Us porto un regal."),
            s("¡Dame el pan!", "{Dona'm|Dóna'm} el pa!"),
        ),
    ),
    GuideTopic(
        concept = "Interrogatives and relatives",
        heading = "5. Basic Interrogative & Relative Pronouns",
        sentences = listOf(
            // qui
            s("¿Quién viene a la fiesta?", "Qui ve a la festa?"),
            s("¿Con quién hablas?", "Amb qui parles?"),
            s("La chica con quien hablo es mi prima.", "La noia amb qui parlo és la meva cosina."),
            // què
            s("¿Qué haces?", "Què fas?"),
            s("¿De qué habláis?", "De què parleu?"),
            s("¿Qué quieres comer?", "Què vols menjar?"),
            // que
            s("El libro que leo es muy bueno.", "El llibre que llegeixo és molt bo."),
            s("La chica que vive aquí es médica.", "La noia que viu aquí és metgessa."),
            s("Creo que tienes razón.", "Crec que tens raó."),
            // quin, quina, quins, quines
            s("¿Qué hora es?", "Quina hora és?"),
            s("¿Cuál quieres? (el libro)", "Quin vols?"),
            s("¿Qué libros lees?", "Quins llibres llegeixes?"),
            s("¿Qué flores te gustan?", "Quines flors t'agraden?"),
            s("¿En qué piso vives?", "{En|A} quin pis vius?"),
        ),
    ),
)

private val pronounsB1 = listOf(
    GuideTopic(
        concept = "The pronoun ho",
        heading = "1. The Neutral Pronoun ho",
        sentences = listOf(
            s("¿Sabes que mañana lloverá? Sí, lo sé.", "Saps que demà plourà? Sí, ho sé."),
            s("No lo entiendo.", "No ho entenc."),
            s("¿Quién ha hecho esto? Lo he hecho yo.", "Qui ha fet això? Ho he fet jo."),
            s("¿Estás cansado? Sí, lo estoy.", "Estàs cansat? Sí, ho estic."),
            s("¿Tu hermana es médica? Sí, lo es.", "La teva germana és metgessa? Sí, ho és."),
            s("¿Parece fácil? Sí, lo parece.", "Sembla fàcil? Sí, ho sembla."),
            s("¡Dímelo!", "Digues-m'ho!"),
        ),
    ),
    GuideTopic(
        concept = "The pronoun en",
        heading = "2. The Pronoun en",
        sentences = listOf(
            // partitive
            s("¿Tienes hermanos? Sí, tengo dos.", "Tens germans? Sí, en tinc dos."),
            s("¿Quieres café? No, no quiero.", "Vols cafè? No, no en vull."),
            s("¿Cuántas manzanas hay? Hay tres.", "Quantes pomes hi ha? N'hi ha tres."),
            s("¿Compras pan? Sí, compro un poco.", "Compres pa? Sí, en compro {una mica|un poc}."),
            s("¿Tienes muchos amigos? Sí, tengo muchos.", "Tens molts amics? Sí, en tinc molts."),
            // de + place or topic
            s("¿Vienes de Girona? Sí, vengo de allí ahora mismo.", "{Vens|Véns} de Girona? Sí, en vinc ara mateix."),
            s("¿Te acuerdas de aquel día? Sí, me acuerdo.", "Et recordes d'aquell dia? Sí, me'n recordo.", "Te'n recordes, d'aquell dia? Sí, me'n recordo."),
            s("¿Hablamos del viaje? Sí, hablamos de ello mañana.", "Parlem del viatge? Sí, en parlem demà."),
            s("¿Salís del cine ahora? Sí, salimos ahora.", "Sortiu del {cinema|cine} ara? Sí, en sortim ara."),
        ),
    ),
    GuideTopic(
        concept = "The pronoun hi",
        heading = "3. The Pronoun hi",
        sentences = listOf(
            // places
            s("¿Vas a la playa? Sí, voy cada día.", "Vas a la platja? Sí, hi vaig cada dia."),
            s("¿El libro está en la mesa? Sí, está.", "El llibre {és|està} {a|sobre} la taula? Sí, hi {és|està}."),
            s("¿Vives en Barcelona? Sí, vivo allí.", "Vius a Barcelona? Sí, hi visc."),
            s("¿Hay leche en la nevera? Sí, hay.", "Hi ha llet a la nevera? Sí, n'hi ha."),
            // verbs with a, en, amb
            s("¿Piensas en las vacaciones? Sí, pienso en ellas a menudo.", "Penses en les vacances? Sí, hi penso sovint."),
            s("¿Juegas al tenis? Sí, juego los sábados.", "Jugues {a|al} tennis? Sí, hi jugo els dissabtes."),
            // seeing and hearing
            s("No veo bien sin gafas.", "No hi veig bé sense ulleres."),
            s("Con este ruido no oigo bien.", "Amb aquest soroll no hi sento bé."),
        ),
    ),
    GuideTopic(
        concept = "Combining weak pronouns",
        heading = "4. Combining Weak Pronouns",
        sentences = listOf(
            // l'hi, la hi, els hi, les hi
            s("¿Le das el libro a Marta? Sí, se lo doy.", "Dones el llibre a la Marta? Sí, l'hi dono."),
            s("¿Le dejas el coche a tu hermano? Sí, se lo dejo.", "Deixes el cotxe al teu germà? Sí, l'hi deixo."),
            s("¿Le das la llave a Pere? Sí, se la doy.", "Dones la clau al Pere? Sí, la hi dono."),
            s("¿Le enseñas la casa a tu madre? Sí, se la enseño.", "Ensenyes la casa a la teva mare? Sí, la hi ensenyo."),
            s("¿Le das los libros a Marta? Sí, se los doy.", "Dones els llibres a la Marta? Sí, els hi dono."),
            s("¿Les compras los regalos a los niños? Sí, se los compro.", "Compres els regals als nens? Sí, els hi compro."),
            s("¿Le das las llaves a Pere? Sí, se las doy.", "Dones les claus al Pere? Sí, les hi dono."),
            s("¿Les mandas las fotos a tus padres? Sí, se las mando.", "Envies les fotos als teus pares? Sí, les hi envio."),
            // first and second person
            s("¿Me compras el periódico? Sí, te lo compro.", "Em compres el diari? Sí, te'l compro."),
            s("¿Me das los billetes? Sí, te los doy.", "Em dones els bitllets? Sí, te'ls dono."),
            s("¿Me dejas tu bicicleta? Sí, te la dejo.", "Em deixes la teva bicicleta? Sí, te la deixo."),
            s("¿Nos explicas la verdad? Sí, os la explico.", "Ens expliques la veritat? Sí, us l'explico."),
            s("Os lo envío hoy. (el paquete)", "Us l'envio avui."),
            s("Nos las traen mañana. (las sillas)", "Ens les porten demà."),
            s("¿Me lo puedes repetir?", "M'ho pots repetir?", "Pots repetir-m'ho?"),
            s("Te lo digo mañana. (eso)", "T'ho dic demà."),
            s("¡Explícamelo! (eso)", "Explica-m'ho!"),
            s("¿Quieres pan? Te doy un poco.", "Vols pa? Te'n dono {una mica|un poc}."),
            s("Tráeme dos. (manzanas)", "Porta-me'n dues."),
        ),
    ),
    GuideTopic(
        concept = "Relative pronouns",
        heading = "5. Advanced Relative Pronouns",
        sentences = listOf(
            // el qual, la qual, els quals, les quals
            s("La empresa para la que trabajo es internacional.", "L'empresa {per a|per} la qual treballo és internacional."),
            s("El amigo con el que viajo es de Vic.", "L'amic amb {el qual|qui} viatjo és de Vic."),
            s("Las amigas con las que salgo son muy divertidas.", "Les amigues amb {les quals|qui} surto són molt divertides."),
            s("El parque delante del cual vivo es enorme.", "El parc davant del qual visc és enorme."),
            // el que, la que, els que, les que
            s("Los que quieran venir, que levanten la mano.", "Els que vulguin venir, que aixequin la mà."),
            s("La que lleva gafas es mi hermana.", "La que porta ulleres és la meva germana."),
            s("¿Qué libro quieres? El que está en la mesa.", "Quin llibre vols? El que {és|està} {a|sobre} la taula."),
            // el que: a whole idea
            s("Llegó tarde, lo que me molestó mucho.", "Va arribar tard, {el que|cosa que|la qual cosa} em va molestar molt."),
            s("No entiendo lo que dices.", "No entenc {el que|allò que} dius."),
            // on
            s("El bar donde cenamos ayer es muy acogedor.", "El bar on vam sopar ahir és molt acollidor."),
            s("Esta es la casa donde vivo.", "Aquesta és la casa on visc."),
            s("El pueblo donde nací es pequeño.", "El poble on vaig néixer és petit."),
        ),
    ),
)

val pronounsPractice: Map<String, List<GuideTopic>> =
    mapOf("A1" to pronounsA1, "A2" to pronounsA2, "B1" to pronounsB1)

// ----------------------------------------------------------------------------------------------
// Adjectives.
//
// "Feliç" is one-ending in the standard language (una nena feliç), so that's the model answer,
// though the colloquial "feliça" is accepted too.

private val adjectivesA1 = listOf(
    GuideTopic(
        concept = "Two-ending adjectives",
        heading = "A. Two-Ending Adjectives",
        sentences = listOf(
            s("El chico es alto y la chica también es alta.", "El noi és alt i la noia també és alta."),
            s("Tengo un coche verde.", "Tinc un cotxe verd."),
            s("Vivo en una casa verde.", "Visc {en|a} una casa verda."),
            s("El libro rojo es mío.", "El llibre vermell és {meu|el meu}."),
            s("La mesa roja es nueva.", "La taula vermella és nova."),
            s("Es un hombre guapo.", "És un home {maco|guapo}."),
            s("Es una mujer guapa.", "És una dona {maca|guapa}."),
            s("Es un piso moderno.", "És un pis modern."),
            s("Es una cocina moderna.", "És una cuina moderna."),
            s("Llevo un traje negro.", "Porto un vestit negre."),
            s("Llevo una falda negra.", "Porto una faldilla negra."),
            s("La gata es pequeña.", "La gata és petita."),
            // jove stays the same
            s("La niña es joven.", "La nena és jove."),
        ),
    ),
    GuideTopic(
        concept = "One-ending adjectives",
        heading = "B. One-Ending Adjectives",
        sentences = listOf(
            s("Es un problema fácil.", "És un problema fàcil."),
            s("Es una pregunta fácil.", "És una pregunta fàcil."),
            s("Mi hermano es muy inteligente.", "El meu germà és molt intel·ligent."),
            s("Mi hermana es muy inteligente.", "La meva germana és molt intel·ligent."),
            s("Hoy es un día alegre.", "Avui és un dia alegre."),
            s("Es una fiesta alegre.", "És una festa alegre."),
            s("Mi padre es optimista.", "El meu pare és optimista."),
            s("Mi madre es optimista.", "La meva mare és optimista."),
            s("Es una ciudad grande.", "És una ciutat gran."),
            s("Es una película interesante.", "És una pel·lícula interessant."),
            s("La sopa es excelente.", "La sopa és excel·lent."),
        ),
    ),
    GuideTopic(
        concept = "Plural adjectives",
        heading = "2. Number Agreement",
        sentences = listOf(
            s("Los chicos son altos.", "Els nois són alts."),
            s("Las chicas son altas.", "Les noies són altes."),
            s("Los ejercicios son fáciles.", "Els exercicis són fàcils."),
            s("Las preguntas son fáciles.", "Les preguntes són fàcils."),
            s("Mis amigos son inteligentes.", "Els meus amics són intel·ligents."),
            s("Las camisas son negras.", "Les camises són negres."),
            s("Mis padres son optimistas.", "Els meus pares són optimistes."),
            s("Mis hermanas son optimistas.", "Les meves germanes són optimistes."),
            s("Los coches son verdes.", "Els cotxes són verds."),
            s("Las casas son modernas.", "Les cases són modernes."),
        ),
    ),
    GuideTopic(
        concept = "Adjective placement",
        heading = "3. Basic Adjective Placement",
        sentences = listOf(
            // after the noun
            s("Tengo un coche rojo.", "Tinc un cotxe vermell."),
            s("Barcelona es una ciudad grande.", "Barcelona és una ciutat gran."),
            s("Los estudiantes aplicados aprueban.", "Els estudiants aplicats aproven."),
            s("Tengo una casa pequeña.", "Tinc una casa petita."),
            // bo, mal, petit before the noun
            s("¡Buenos días!", "Bon dia!"),
            s("¡Buenas noches!", "Bona nit!"),
            s("Es un buen amigo.", "És un bon amic."),
            s("Es una buena idea.", "És una bona idea."),
            s("Hace mal tiempo.", "Fa mal temps."),
            s("Vivo en un pequeño pueblo.", "Visc {en|a} un petit poble.", "Visc {en|a} un poble petit."),
        ),
    ),
)

private val adjectivesA2 = listOf(
    GuideTopic(
        concept = "Spelling changes",
        heading = "1. Orthographic Changes",
        sentences = listOf(
            // groc
            s("El coche es amarillo.", "El cotxe és groc."),
            s("La flor es amarilla.", "La flor és groga."),
            s("Los plátanos son amarillos.", "Els plàtans són grocs."),
            s("Las hojas son amarillas.", "Les fulles són grogues."),
            // blanc
            s("Tengo un perro blanco.", "Tinc un gos blanc."),
            s("La pared es blanca.", "La paret és blanca."),
            s("Las camisas son blancas.", "Les camises són blanques."),
            // boig
            s("Ese hombre está loco.", "Aquell home està boig."),
            s("Mi vecina está loca.", "La meva veïna està boja."),
            s("Mis amigos están locos.", "Els meus amics estan boigs."),
            s("Aquellas chicas están locas.", "Aquelles noies estan boges."),
            // feliç
            s("Mi abuelo es feliz.", "El meu avi és feliç."),
            s("Mi abuela es feliz.", "La meva àvia és {feliç|feliça}."),
            s("Los niños son felices.", "Els nens són feliços."),
            s("Las niñas son felices.", "Les nenes són felices."),
            // antic
            s("Es una ciudad antigua.", "És una ciutat antiga."),
            s("Son libros antiguos.", "Són llibres antics."),
            s("Son casas antiguas.", "Són cases antigues."),
            // gros, baix
            s("Es un hombre gordo.", "És un home gros."),
            s("La gata está gorda.", "La gata està grossa."),
            s("Los gatos están gordos.", "Els gats estan grossos."),
            s("Mi hermano es bajo.", "El meu germà és baix."),
            s("Las sillas son bajas.", "Les cadires són baixes."),
            s("Los muros son bajos.", "Els murs són baixos."),
        ),
    ),
    GuideTopic(
        concept = "Consonant shifts",
        heading = "2. Consonant Shifts in Gender",
        sentences = listOf(
            // -u to -va
            s("Tengo un coche nuevo.", "Tinc un cotxe nou."),
            s("Tengo una bicicleta nueva.", "Tinc una bicicleta nova."),
            s("El cielo es azul.", "El cel és blau."),
            s("La camisa es azul.", "La camisa és blava."),
            s("Mi abuelo es muy activo.", "El meu avi és molt actiu."),
            s("Mi abuela es muy activa.", "La meva àvia és molt activa."),
            // -t to -da, -ta
            s("El vaso está vacío.", "El got està buit."),
            s("La botella está vacía.", "L'ampolla està buida."),
            s("El café está frío.", "El cafè està fred."),
            s("La sopa está fría.", "La sopa està freda."),
            s("El té está caliente.", "El te està calent."),
            s("La leche está caliente.", "La llet està calenta."),
            // -n reappears
            s("El vino es bueno.", "El vi és bo."),
            s("La paella es buena.", "La paella és bona."),
            s("Los tomates son buenos.", "Els tomàquets són bons."),
            s("El vaso está lleno.", "El got està ple."),
            s("La sala está llena.", "La sala està plena."),
            s("Mi amigo es catalán.", "El meu amic és català."),
            s("Mi amiga es catalana.", "La meva amiga és catalana."),
            s("Mis amigos son catalanes.", "Els meus amics són catalans."),
            s("La mesa es redonda.", "La taula és rodona."),
        ),
    ),
    GuideTopic(
        concept = "Masculine plurals",
        heading = "3. Masculine Plural Irregularities",
        sentences = listOf(
            s("Los gatos son grises.", "Els gats són grisos."),
            s("Los pasteles son dulces.", "Els pastissos són dolços."),
            s("Los platos están llenos.", "Els plats estan plens."),
            s("Los vasos están vacíos.", "Els gots estan buits."),
        ),
    ),
    GuideTopic(
        concept = "Comparatives",
        heading = "4. Comparatives",
        sentences = listOf(
            s("Mi hermano es más alto que mi hermana.", "El meu germà és més alt que la meva germana."),
            s("Barcelona es más grande que Girona.", "Barcelona és més gran que Girona."),
            s("El tren es más rápido que el autobús.", "El tren és més ràpid que l'autobús."),
            s("Este coche es menos rápido que el otro.", "Aquest cotxe és menys ràpid que l'altre."),
            s("Esta pregunta es menos difícil que aquella.", "Aquesta pregunta és menys difícil que aquella."),
            s("La película es tan interesante como el libro.", "La pel·lícula és tan interessant com el llibre."),
            s("Mi casa es tan grande como la tuya.", "La meva casa és tan gran com la teva."),
            // millor, pitjor, major, menor
            s("Este vino es mejor que aquel.", "Aquest vi és millor que aquell."),
            s("Hoy el tiempo es peor que ayer.", "Avui el temps és pitjor que ahir."),
            s("Mi hermana mayor vive en Madrid.", "La meva germana {gran|major} viu a Madrid."),
            s("Mi hermano menor tiene diez años.", "El meu germà {petit|menor} té deu anys."),
        ),
    ),
)

private val adjectivesB1 = listOf(
    GuideTopic(
        concept = "Position and meaning",
        heading = "1. Meaning Changes Based on Position",
        sentences = listOf(
            // gran
            s("Gaudí fue un gran hombre.", "Gaudí va ser un gran home.", "Gaudí fou un gran home."),
            s("Mi abuelo es un hombre mayor.", "El meu avi és un home gran."),
            // pobre
            s("¡Pobre chico! Ha perdido el tren.", "Pobre noi! Ha perdut el tren."),
            s("Es un chico pobre; no tiene dinero.", "És un noi pobre; no té diners."),
            // nou
            s("Mi nuevo coche es de segunda mano.", "El meu nou cotxe és de segona mà."),
            s("Me he comprado un coche nuevo.", "M'he comprat un cotxe nou."),
            // vell
            s("Es un viejo amigo de la familia.", "És un vell amic de la família."),
            s("Es un perro viejo.", "És un gos vell."),
            // mateix, cert, simple
            s("Llegamos el mismo día.", "Vam arribar el mateix dia."),
            s("Siento una cierta tristeza.", "Sento una certa tristesa."),
            s("Es una noticia cierta.", "És una notícia certa."),
            s("Solo soy un simple empleado.", "Només {soc|sóc} un simple empleat."),
            s("Es una persona simple.", "És una persona simple."),
        ),
    ),
    GuideTopic(
        concept = "Shortened forms",
        heading = "2. Apocopation",
        sentences = listOf(
            s("Es un buen libro.", "És un bon llibre."),
            s("Ha sido un buen año.", "Ha {estat|sigut} un bon any."),
            s("Es un mal momento.", "És un mal moment."),
            s("Tengo dolor de cabeza.", "Tinc mal de cap."),
            s("El 23 de abril es Sant Jordi.", "El 23 d'abril és Sant Jordi.", "El vint-i-tres d'abril és Sant Jordi."),
            s("Vivo cerca de Sant Antoni.", "Visc a prop de Sant Antoni."),
        ),
    ),
    GuideTopic(
        concept = "Superlatives",
        heading = "3. Superlatives",
        sentences = listOf(
            // relative
            s("Es la ciudad más bonita del mundo.", "És la ciutat més bonica del món."),
            s("Son los alumnos menos participativos de la clase.", "Són els alumnes menys participatius de la classe."),
            s("Es el edificio más alto de la ciudad.", "És l'edifici més alt de la ciutat."),
            s("Es el mejor restaurante del barrio.", "És el millor restaurant del barri."),
            s("Es la peor película del año.", "És la pitjor pel·lícula de l'any."),
            // absolute
            s("Es una casa muy grande.", "És una casa molt gran."),
            s("El parque es grandísimo.", "El parc és grandíssim."),
            s("Tu hermana es guapísima.", "La teva germana és guapíssima."),
            s("Aquellos señores son riquísimos.", "Aquells senyors són riquíssims."),
            s("El viaje fue larguísimo.", "El viatge va ser llarguíssim."),
            s("Estoy felicísimo.", "Estic felicíssim."),
            s("La sopa está buenísima.", "La sopa {és|està} boníssima."),
        ),
    ),
    GuideTopic(
        concept = "Adjectives as nouns",
        heading = "4. Nominalization of Adjectives",
        sentences = listOf(
            s("¿Qué jersey prefieres, el rojo o el azul?", "Quin jersei prefereixes, el vermell o el blau?"),
            s("¿Qué camisa quieres? La blanca.", "Quina camisa vols? La blanca."),
            s("Los ricos y los pobres.", "Els rics i els pobres."),
            s("Los jóvenes salen mucho.", "Els joves surten molt."),
            s("Lo mejor de la vida es la salud.", "El millor de la vida és la salut."),
            s("Me gusta lo dulce.", "M'agrada el dolç."),
            s("Lo difícil es empezar.", "El difícil és començar."),
        ),
    ),
    GuideTopic(
        concept = "Invariable adjectives",
        heading = "5. Compound & Invariable Adjectives",
        sentences = listOf(
            s("Llevo unos pantalones naranja.", "Porto uns pantalons taronja."),
            s("Compro unas camisetas naranja.", "Compro unes samarretes taronja."),
            s("Tengo unos zapatos rosa.", "Tinc unes sabates rosa."),
            s("Quiero una camisa azul cielo.", "Vull una camisa blau cel."),
            s("Tiene los ojos verde oliva.", "Té els ulls verd oliva."),
            s("Es una chica de buen corazón.", "És una noia de bona pasta."),
            s("Son productos sin gluten.", "Són productes sense gluten."),
        ),
    ),
)

val adjectivesPractice: Map<String, List<GuideTopic>> =
    mapOf("A1" to adjectivesA1, "A2" to adjectivesA2, "B1" to adjectivesB1)

// ----------------------------------------------------------------------------------------------
// Adverbs.
//
// With mai, ningú and the like before the verb, "no" is optional, so both are accepted.

private val adverbsA1 = listOf(
    GuideTopic(
        concept = "Adverbs of place",
        heading = "1. Adverbs of Place",
        sentences = listOf(
            s("Ven aquí, por favor.", "Vine aquí, si us plau."),
            s("Espérame aquí.", "Espera'm aquí."),
            s("Mi casa está allí.", "La meva casa {és|està} {allà|allí}."),
            s("¿Qué hay allí?", "Què hi ha {allà|allí}?"),
            s("Los niños están dentro.", "Els nens {són|estan} {a dins|dins}."),
            s("El perro está fuera.", "El gos {és|està} {a fora|fora}."),
            s("Vivo arriba.", "Visc a dalt."),
            s("La cocina está abajo.", "La cuina {és|està} a baix."),
            s("El supermercado está cerca.", "El supermercat {és|està} a prop."),
            s("¿Hay una farmacia cerca?", "Hi ha una farmàcia a prop?"),
            s("Vivo lejos.", "Visc lluny."),
            s("La estación está muy lejos.", "L'estació {és|està} molt lluny."),
        ),
    ),
    GuideTopic(
        concept = "Adverbs of time",
        heading = "2. Adverbs of Time",
        sentences = listOf(
            s("Ahora estudio catalán.", "Ara estudio català."),
            s("Hoy no trabajo.", "Avui no treballo."),
            s("Ayer era lunes.", "Ahir era dilluns."),
            s("Mañana trabajo.", "Demà treballo."),
            s("Siempre llego tarde.", "Sempre arribo tard."),
            s("Nunca como carne.", "No menjo mai carn.", "Mai {no |}menjo carn."),
            s("Voy a la playa a menudo.", "Vaig a la platja sovint.", "Sovint vaig a la platja."),
            s("A veces leo en el parque.", "{A|De} vegades llegeixo al parc."),
            s("Me levanto pronto.", "{M'aixeco|Em llevo} {aviat|d'hora}."),
            s("¡Hasta pronto!", "Fins aviat!"),
            s("Llego tarde al trabajo.", "Arribo tard a la feina."),
        ),
    ),
    GuideTopic(
        concept = "Adverbs of quantity",
        heading = "3. Adverbs of Quantity",
        sentences = listOf(
            // invariable as adverbs
            s("Ellos trabajan mucho.", "Ells treballen molt."),
            s("Ellas son muy altas.", "Elles són molt altes."),
            s("Como poco.", "Menjo poc."),
            s("Hablas demasiado.", "Parles massa."),
            s("Es bastante caro.", "És bastant car."),
            s("No está nada cansado.", "No està gens cansat."),
            s("Solo tengo cinco euros.", "Només tinc cinc euros."),
            // agreeing as determiners
            s("Tengo muchos libros.", "Tinc molts llibres."),
            s("Hay muchas personas.", "Hi ha moltes persones."),
            s("Tengo poco tiempo.", "Tinc poc temps."),
            s("Hay demasiada gente.", "Hi ha massa gent."),
            s("Tenemos suficiente dinero.", "Tenim prou diners.", "Tenim {bastants|prou} diners."),
        ),
    ),
    GuideTopic(
        concept = "Yes, no, also, neither, maybe",
        heading = "4. Affirmation, Negation, and Doubt",
        sentences = listOf(
            s("Sí, quiero un café.", "Sí, vull un cafè."),
            s("No hablo alemán.", "No parlo alemany."),
            s("Yo también quiero café.", "Jo també vull cafè."),
            s("Ella también habla inglés.", "Ella també parla anglès."),
            s("Yo tampoco tengo tiempo.", "Jo tampoc {|no }tinc temps."),
            s("A mí tampoco me gusta.", "A mi tampoc {|no }m'agrada."),
            s("Quizás lloverá mañana.", "Potser plourà demà."),
            s("Quizás viene esta tarde.", "Potser ve aquesta tarda."),
        ),
    ),
    GuideTopic(
        concept = "Adverb placement",
        heading = "5. Basic Placement Rules",
        sentences = listOf(
            s("Hablas bien el catalán.", "Parles bé {el |}català."),
            s("Ella canta muy bien.", "Ella canta molt bé."),
            s("Este café está demasiado caliente.", "Aquest cafè {és|està} massa calent."),
            s("Es muy tarde.", "És molt tard."),
            s("Mañana iremos a la playa.", "Demà anirem a la platja.", "Anirem a la platja demà."),
        ),
    ),
)

private val adverbsA2 = listOf(
    GuideTopic(
        concept = "Adverbs with -ment",
        heading = "1. Forming Adverbs with -ment",
        sentences = listOf(
            s("Conduce rápidamente.", "Condueix ràpidament."),
            s("Camina lentamente.", "Camina lentament."),
            s("Abre la puerta lentamente.", "Obre la porta lentament."),
            s("Lo he hecho fácilmente.", "Ho he fet fàcilment."),
            s("Vivieron felizmente.", "Van viure feliçment."),
            s("Habla claramente.", "Parla clarament."),
            s("Está locamente enamorado.", "Està bojament enamorat."),
            s("Normalmente como a las dos.", "Normalment {dino|menjo} a les dues."),
            s("Realmente es muy bueno.", "Realment és molt bo."),
            // -ment on both
            s("Habla clara y pausadamente.", "Parla clarament i pausadament."),
            s("Lo explica clara y fácilmente.", "Ho explica clarament i fàcilment."),
        ),
    ),
    GuideTopic(
        concept = "Good and well, bad and badly",
        heading = "2. Adjective vs. Adverb Pairs",
        sentences = listOf(
            // bo, bé, ben
            s("Es un buen estudiante.", "És un bon estudiant."),
            s("Canta muy bien.", "Canta molt bé."),
            s("Me encuentro bien.", "Em trobo bé."),
            s("Está bien hecho.", "Està ben fet."),
            s("La paella está muy buena.", "La paella {és|està} molt bona."),
            // mal, dolent, malament
            s("Hace mal tiempo.", "Fa mal temps."),
            s("Es una mala idea.", "És una mala idea."),
            s("Lo has escrito mal.", "Ho has escrit malament."),
            s("Duermo mal.", "Dormo malament."),
            // fort, baix
            s("¡Habla más fuerte!", "Parla més fort!"),
            s("Habla bajo, por favor.", "Parla baix, si us plau."),
        ),
    ),
    GuideTopic(
        concept = "Double negatives",
        heading = "3. Double Negatives",
        sentences = listOf(
            s("No veo a nadie.", "No veig ningú."),
            s("No hay nadie en casa.", "No hi ha ningú a casa."),
            s("Nunca voy al cine.", "No vaig mai al {cinema|cine}.", "Mai {no |}vaig al {cinema|cine}."),
            s("No tengo nada de hambre.", "No tinc gens de gana."),
            s("No quiero nada.", "No vull res."),
            s("No lo encuentro en ninguna parte.", "No {el|ho} trobo enlloc."),
            s("Nadie lo sabe.", "Ningú {no |}ho sap."),
            s("Nunca llega a la hora.", "Mai {no |}arriba a l'hora.", "No arriba mai a l'hora."),
        ),
    ),
    GuideTopic(
        concept = "Comparing adverbs",
        heading = "4. Comparatives of Adverbs",
        sentences = listOf(
            s("Ella corre más rápido que yo.", "Ella corre més {ràpidament|ràpid} que jo."),
            s("Vive menos lejos que antes.", "Viu menys lluny que abans."),
            s("Lo haces tan bien como el profesor.", "Ho fas tan bé com el professor."),
            s("Llego más tarde que tú.", "Arribo més tard que tu."),
            s("Habla más despacio, por favor.", "Parla més {a poc a poc|lentament}, si us plau."),
            // millor, pitjor, més, menys
            s("Hoy me encuentro mejor.", "Avui em trobo millor."),
            s("Canto peor que mi hermana.", "Canto pitjor que la meva germana."),
            s("Ahora trabajo más.", "Ara treballo més."),
            s("Come menos que antes.", "Menja menys que abans."),
        ),
    ),
)

private val adverbsB1 = listOf(
    GuideTopic(
        concept = "Encara and ja",
        heading = "A. Encara vs. Ja",
        sentences = listOf(
            s("Todavía llueve.", "Encara plou."),
            s("Todavía no he terminado.", "Encara no he acabat."),
            s("¿Todavía trabajas allí?", "Encara treballes {allà|allí}?"),
            s("Ya he terminado.", "Ja he acabat."),
            s("¿Ya has comido?", "Ja has {dinat|menjat}?"),
            s("Ya es tarde.", "Ja és tard."),
            s("Ya no vivo en Barcelona.", "Ja no visc a Barcelona."),
            s("Ya no fumo.", "Ja no fumo."),
        ),
    ),
    GuideTopic(
        concept = "Aleshores, llavors and després",
        heading = "B. Aleshores / Llavors vs. Després",
        sentences = listOf(
            s("Vivía en Girona; entonces era muy joven.", "Vivia a Girona; {aleshores|llavors} era molt jove."),
            s("Si no vienes, entonces me voy.", "Si no {vens|véns}, {llavors|aleshores} me'n vaig."),
            s("Primero comeremos y después tomaremos un café.", "Primer dinarem i després {farem|prendrem} un cafè."),
            s("Después de cenar, vemos la tele.", "Després de sopar, {mirem|veiem} la {tele|televisió}."),
            s("Lo haré después.", "Ho faré després."),
        ),
    ),
    GuideTopic(
        concept = "Només, tan sols and solament",
        heading = "C. Només vs. Tan sols vs. Solament",
        sentences = listOf(
            s("Solo quería ayudar.", "{Només|Tan sols|Solament} volia ajudar."),
            s("Solo hablo un poco de catalán.", "{Només|Tan sols|Solament} parlo una mica de català."),
            s("Tan solo son las ocho.", "{Tan sols|Només} són les vuit."),
        ),
    ),
    GuideTopic(
        concept = "Gaire, molt and gens",
        heading = "D. Gaire vs. Molt vs. Gens",
        sentences = listOf(
            s("Es muy fácil.", "És molt fàcil."),
            s("No es nada fácil.", "No és gens fàcil."),
            s("No tengo nada de frío.", "No tinc gens de fred."),
            s("No me gusta mucho.", "No m'agrada gaire."),
            s("No tengo mucho tiempo.", "No tinc gaire temps."),
            s("No está muy lejos.", "No {és|està} gaire lluny."),
            s("¿Esperas mucho rato?", "Que esperes gaire estona?", "Esperes gaire estona?"),
        ),
    ),
    GuideTopic(
        concept = "Replacing adverbs with hi and en",
        heading = "2. Replacing Adverbs with Pronouns",
        sentences = listOf(
            // hi
            s("¿Vas a menudo a la biblioteca? Sí, voy cada día.", "Vas sovint a la biblioteca? Sí, hi vaig cada dia."),
            s("¿El gato está debajo de la mesa? Sí, está.", "El gat {és|està} sota la taula? Sí, hi {és|està}."),
            s("¿Estás en casa? Sí, estoy.", "Ets a casa? Sí, hi {soc|sóc}.", "Estàs a casa? Sí, hi estic."),
            s("¿Comes en el restaurante? Sí, como allí cada día.", "{Menges|Dines} al restaurant? Sí, hi {menjo|dino} cada dia."),
            // en
            s("¿Vienes del trabajo? Sí, vengo ahora mismo.", "{Vens|Véns} de la feina? Sí, en vinc ara mateix."),
            s("¿Sales de casa ahora? Sí, salgo ahora.", "Surts de casa ara? Sí, en surto ara."),
        ),
    ),
    GuideTopic(
        concept = "Adverbial phrases",
        heading = "3. Essential B1 Adverbial Phrases",
        sentences = listOf(
            s("¡Ya voy, enseguida!", "Ara vinc, de seguida!"),
            s("Vuelvo enseguida.", "Torno de seguida."),
            s("Nos vemos de vez en cuando.", "Ens veiem de tant en tant."),
            s("Habla despacio, por favor.", "Parla a poc a poc, si us plau."),
            s("Aprendo catalán poco a poco.", "Aprenc català a poc a poc."),
            s("De repente, se apagó la luz.", "De sobte, es va apagar {el|la} llum."),
            s("¿Me lo dices de verdad?", "M'ho dius de debò?"),
            s("Es barato y, además, es bueno.", "És barat i, {a més a més|a més}, és bo."),
            s("A continuación os explicamos la noticia.", "Tot seguit us expliquem la notícia."),
            s("Al menos lo hemos intentado.", "{Almenys|Com a mínim} ho hem intentat."),
            s("Se sabe la canción de memoria.", "Se sap la cançó de memòria."),
            s("Siempre trabaja a conciencia.", "Sempre treballa a consciència.", "Treballa sempre a consciència."),
        ),
    ),
)

val adverbsPractice: Map<String, List<GuideTopic>> =
    mapOf("A1" to adverbsA1, "A2" to adverbsA2, "B1" to adverbsB1)

// ----------------------------------------------------------------------------------------------
// Verbs.
//
// The subject pronoun is optional wherever Spanish leaves it out. The past-tense auxiliaries'
// longer forms (vares, vàrem, vàreu, varen) are accepted alongside vas, vam, vau, van.

private val verbsA1 = listOf(
    GuideTopic(
        concept = "The three conjugations",
        heading = "1. The Three Conjugations",
        sentences = listOf(
            s("Me gusta cantar.", "M'agrada cantar."),
            s("Quiero trabajar aquí.", "Vull treballar aquí."),
            s("No quiero perder el tren.", "No vull perdre el tren."),
            s("Quiero beber agua.", "Vull beure aigua."),
            s("Necesito dormir.", "Necessito dormir."),
            s("Me gusta leer.", "M'agrada llegir."),
        ),
    ),
    GuideTopic(
        concept = "Present tense",
        heading = "2. Present Indicative",
        sentences = listOf(
            // parlar
            s("Hablo catalán.", "{|Jo }parlo català."),
            s("¿Hablas inglés?", "{|Tu }parles anglès?"),
            s("Ella habla muy bien.", "Ella parla molt bé."),
            s("Hablamos mañana.", "Parlem demà."),
            s("¿Habláis francés?", "{|Vosaltres }parleu francès?"),
            s("Ellos hablan mucho.", "Ells parlen molt."),
            // perdre
            s("Siempre pierdo las llaves.", "Sempre perdo les claus."),
            s("Pierdes el tiempo.", "Perds el temps."),
            s("El equipo pierde.", "L'equip perd."),
            s("Perdemos el autobús.", "Perdem l'autobús."),
            // dormir
            s("Duermo ocho horas.", "Dormo vuit hores."),
            s("¿Duermes bien?", "Dorms bé?"),
            s("El bebé duerme.", "El nadó dorm."),
            s("Dormimos poco.", "Dormim poc."),
            s("Ellos duermen en el hotel.", "Ells dormen a l'hotel."),
            // llegir
            s("Leo un libro.", "Llegeixo un llibre."),
            s("¿Lees el periódico?", "Llegeixes el diari?"),
            s("Ella lee mucho.", "Ella llegeix molt."),
            s("Leemos en clase.", "Llegim a classe."),
            s("¿Qué leéis?", "Què llegiu?"),
            s("Los niños leen cuentos.", "Els nens llegeixen contes."),
            // spelling changes
            s("¿Tocas la guitarra?", "Toques la guitarra?"),
            s("Tocamos el piano.", "Toquem el piano."),
            s("¿Pagas tú?", "Pagues tu?"),
            s("Pagamos la cuenta.", "Paguem el compte."),
            s("¿A qué hora empiezas?", "A quina hora comences?"),
            s("Empezamos a las nueve.", "Comencem a les nou."),
            s("¿Viajas mucho?", "Viatges molt?"),
            s("Viajamos en verano.", "Viatgem a l'estiu."),
        ),
    ),
    GuideTopic(
        concept = "Essential irregular verbs",
        heading = "3. Essential Irregular Verbs in the Present",
        sentences = listOf(
            // ser
            s("Soy de Valencia.", "{|Jo }{soc|sóc} de València."),
            s("¿Eres estudiante?", "Ets estudiant?"),
            s("Somos amigos.", "Som amics."),
            s("Ellos son altos.", "Ells són alts."),
            // estar
            s("Estoy bien.", "Estic bé."),
            s("¿Cómo estás?", "Com estàs?"),
            s("Estamos cansados.", "Estem cansats."),
            s("¿Dónde estáis?", "On {sou|esteu}?"),
            // tenir
            s("Tengo dos hermanos.", "Tinc dos germans."),
            s("¿Tienes hambre?", "Tens gana?"),
            s("Ella tiene un gato.", "Ella té un gat."),
            s("Tenemos tiempo.", "Tenim temps."),
            s("Ellos tienen razón.", "Ells tenen raó."),
            // anar
            s("Voy al trabajo.", "Vaig a la feina."),
            s("¿Adónde vas?", "On vas?"),
            s("Vamos a la playa.", "Anem a la platja."),
            s("¿Vais al cine?", "Aneu al {cinema|cine}?"),
            s("Ellos van en tren.", "Ells van en tren."),
            // fer
            s("Hago los deberes.", "Faig els deures."),
            s("¿Qué haces?", "Què fas?"),
            s("Hace calor.", "Fa calor."),
            s("Hacemos la cena.", "Fem el sopar."),
            s("¿Qué hacéis esta noche?", "Què feu aquesta nit?"),
            s("Ellos hacen deporte.", "Ells fan esport."),
        ),
    ),
    GuideTopic(
        concept = "Ser and estar",
        heading = "4. Ser vs. Estar",
        sentences = listOf(
            // ser
            s("Soy catalán.", "{|Jo }{soc|sóc} català."),
            s("Mi hermano es médico.", "El meu germà és metge."),
            s("La fiesta es en mi casa.", "La festa és a casa meva.", "La festa és a la meva casa."),
            s("El concierto es a las ocho.", "El concert és a les vuit."),
            s("Es lunes.", "És dilluns."),
            // estar
            s("Estoy cansado.", "Estic cansat."),
            s("Estamos contentos.", "Estem contents."),
            s("Hoy estoy enfermo.", "Avui estic malalt."),
            s("El libro está sobre la mesa.", "El llibre {està|és} {sobre|a} la taula."),
        ),
    ),
    GuideTopic(
        concept = "Reflexive verbs",
        heading = "5. Reflexive Verbs",
        sentences = listOf(
            s("Me levanto a las siete.", "{Em llevo|M'aixeco} a les set."),
            s("¿Cuándo te levantas?", "Quan {et lleves|t'aixeques}?"),
            s("Él se levanta tarde.", "{|Ell }{es lleva|s'aixeca} tard."),
            s("Nos levantamos pronto.", "{Ens llevem|Ens aixequem} {aviat|d'hora}."),
            s("¿Os levantáis temprano?", "{Us lleveu|Us aixequeu} {d'hora|aviat}?"),
            s("Ellos se llaman Pau y Jan.", "{|Ells }es diuen Pau i Jan."),
            s("Me llamo Laura.", "Em dic Laura."),
        ),
    ),
)

private val verbsA2 = listOf(
    GuideTopic(
        concept = "The periphrastic past",
        heading = "1. The Periphrastic Preterite",
        sentences = listOf(
            s("Ayer fui al cine.", "Ahir vaig anar al {cinema|cine}."),
            s("Ayer trabajé mucho.", "Ahir vaig treballar molt."),
            s("Comí paella.", "Vaig menjar paella."),
            s("¿Hablaste con él?", "{Vas|Vares} parlar amb ell?"),
            s("Ella llegó tarde.", "Ella va arribar tard."),
            s("La semana pasada compramos un coche.", "La setmana passada {vam|vàrem} comprar un cotxe."),
            s("El año pasado vivimos en Londres.", "L'any passat {vam|vàrem} viure a Londres."),
            s("¿Qué hicisteis el sábado?", "Què {vau|vàreu} fer {|el }dissabte?"),
            s("Ellos cenaron en un restaurante.", "Ells {van|varen} sopar {en|a} un restaurant."),
        ),
    ),
    GuideTopic(
        concept = "The present perfect",
        heading = "2. The Present Perfect",
        sentences = listOf(
            s("Hoy he trabajado mucho.", "Avui he treballat molt."),
            s("Hoy he dormido bien.", "Avui he dormit bé."),
            s("Esta semana hemos estudiado mucho.", "Aquesta setmana hem estudiat molt."),
            s("¿Has comido?", "Has {dinat|menjat}?"),
            s("¿Has bebido agua?", "Has begut aigua?"),
            s("Este año he perdido las llaves dos veces.", "{Enguany|Aquest any} he perdut les claus dues vegades."),
            s("¿Habéis estado alguna vez en Girona?", "Heu estat {mai|alguna vegada} a Girona?"),
            s("Nunca he visto el mar.", "No he vist mai el mar.", "Mai {no |}he vist el mar."),
            // irregular participles
            s("¿Qué has hecho hoy?", "Què has fet avui?"),
            s("Me ha dicho la verdad.", "M'ha dit la veritat."),
            s("Han escrito una carta.", "Han escrit una carta."),
            s("¿Quién ha abierto la ventana?", "Qui ha obert la finestra?"),
            s("Hemos tomado un taxi.", "Hem {pres|agafat} un taxi."),
        ),
    ),
    GuideTopic(
        concept = "The imperfect",
        heading = "3. The Imperfect",
        sentences = listOf(
            s("Antes hablaba poco catalán.", "Abans parlava poc català."),
            s("Mis padres trabajaban mucho.", "Els meus pares treballaven molt."),
            s("Siempre perdíamos el autobús.", "Sempre perdíem l'autobús."),
            s("Cuando eras pequeño, dormías mucho.", "Quan eres petit, dormies molt."),
            s("Teníamos un perro.", "Teníem un gos."),
            // irregulars
            s("Cuando era pequeño, vivía en Lleida.", "Quan era petit, vivia a Lleida."),
            s("Éramos muy amigos.", "Érem molt amics."),
            s("¿Dónde estabais?", "On {éreu|estàveu}?"),
            s("Eran las cinco.", "Eren les cinc."),
            s("Desde mi casa veía el mar.", "Des de casa meva veia el mar."),
            s("Mi abuelo siempre decía la verdad.", "El meu avi sempre deia la veritat."),
        ),
    ),
    GuideTopic(
        concept = "The future",
        heading = "4. The Simple Future",
        sentences = listOf(
            s("Mañana hablaré con ella.", "Demà parlaré amb ella."),
            s("¿Perderás el tren?", "Perdràs el tren?"),
            s("Mañana lloverá.", "Demà plourà."),
            // irregular stems
            s("Iré a Barcelona.", "Aniré a Barcelona."),
            s("Haré la cena.", "Faré el sopar."),
            s("Tendremos tiempo.", "Tindrem temps."),
            s("¿Vendréis a la fiesta?", "Vindreu a la festa?"),
            s("Podré ayudarte.", "Podré ajudar-te.", "Et podré ajudar."),
            s("Querrán venir.", "Voldran venir."),
            s("Lo sabrás mañana.", "Ho sabràs demà."),
            s("Habrá mucha gente.", "Hi haurà molta gent."),
        ),
    ),
    GuideTopic(
        concept = "The imperative",
        heading = "5. The Affirmative Imperative",
        sentences = listOf(
            // tu
            s("¡Habla más alto!", "Parla més {fort|alt}!"),
            s("¡Duerme!", "Dorm!"),
            s("¡Abre la puerta!", "Obre la porta!"),
            s("¡Ve a casa!", "{Ves|Vés} a casa!"),
            s("¡Haz los deberes!", "Fes els deures!"),
            s("¡Dime la verdad!", "Digues-me la veritat!"),
            s("¡Sé bueno!", "Sigues bo!"),
            s("¡Ten paciencia!", "Tingues paciència!"),
            s("¡Ven aquí!", "Vine aquí!"),
            // vosaltres
            s("¡Hablad más despacio!", "Parleu més {a poc a poc|lentament}!"),
            s("¡Dormid!", "Dormiu!"),
            s("¡Id a la escuela!", "Aneu a l'escola!"),
            s("¡Haced silencio!", "Feu silenci!"),
            s("¡Decidme la verdad!", "Digueu-me la veritat!"),
            s("¡Venid a cenar!", "Veniu a sopar!"),
            // negative
            s("¡No hables!", "No parlis!"),
        ),
    ),
)

private val verbsB1 = listOf(
    GuideTopic(
        concept = "The conditional",
        heading = "1. The Conditional",
        sentences = listOf(
            s("Hablaría con él.", "Parlaria amb ell."),
            s("Me gustaría ir al cine.", "M'agradaria anar al {cinema|cine}."),
            s("¿Podrías ayudarme?", "Podries ajudar-me?", "Em podries ajudar?"),
            s("Querría un café, por favor.", "Voldria un cafè, si us plau."),
            s("Tendría que estudiar más.", "Hauria d'estudiar més."),
            s("Deberías descansar.", "Hauries de descansar."),
            s("Yo no lo haría.", "Jo no ho faria."),
            s("¿Qué harías tú?", "Què faries tu?"),
            s("Iríamos a la playa.", "Aniríem a la platja."),
            s("Vendrían más tarde.", "Vindrien més tard."),
        ),
    ),
    GuideTopic(
        concept = "The present subjunctive",
        heading = "2. The Present Subjunctive",
        sentences = listOf(
            s("Quiero que vengas a la fiesta.", "Vull que vinguis a la festa."),
            s("Cuando tenga dinero, compraré un piso.", "Quan tingui diners, compraré un pis."),
            s("Espero que estés bien.", "Espero que estiguis bé."),
            s("Es necesario que hables con ella.", "Cal que parlis amb ella."),
            s("Dudo que sea verdad.", "Dubto que sigui veritat."),
            s("Quiero que leas este libro.", "Vull que llegeixis aquest llibre."),
            s("Espero que podamos venir.", "Espero que puguem venir."),
            s("No creo que quieran venir.", "No crec que vulguin venir."),
            s("Cuando vayas a Girona, llámame.", "Quan vagis a Girona, truca'm."),
            s("Es posible que lo sepa.", "És possible que ho sàpiga."),
            s("Quiero que durmáis bien.", "Vull que dormiu bé."),
            s("Espero que tengáis suerte.", "Espero que tingueu sort."),
            // negative commands
            s("¡No hagas eso!", "No facis això!"),
            s("¡No pierdas el tren!", "No perdis el tren!"),
            s("¡No hables tan alto!", "No parlis tan {fort|alt}!"),
            s("¡No vayáis solos!", "No aneu sols!"),
        ),
    ),
    GuideTopic(
        concept = "The imperfect subjunctive",
        heading = "3. The Imperfect Subjunctive",
        sentences = listOf(
            s("Si fuera rico, no trabajaría.", "Si fos ric, no treballaria."),
            s("Si tuviera tiempo, viajaría más.", "Si tingués temps, viatjaria més."),
            s("Si tuviera tiempo, leería más.", "Si tingués temps, llegiria més."),
            s("Si hablaras catalán, lo entenderías.", "Si parlessis català, ho entendries."),
            s("Si hiciera sol, iríamos a la playa.", "Si fes sol, aniríem a la platja."),
            s("Quería que vinieras.", "Volia que vinguessis."),
            s("Si fuéramos más jóvenes, viajaríamos más.", "Si fóssim més joves, viatjaríem més."),
            s("Si tuvierais coche, podríais venir.", "Si tinguéssiu cotxe, podríeu venir."),
            s("Me pidió que hablara más despacio.", "Em va demanar que parlés més {a poc a poc|lentament}."),
        ),
    ),
    GuideTopic(
        concept = "Verbal periphrases",
        heading = "4. Essential Verbal Periphrases",
        sentences = listOf(
            // haver de, caldre
            s("Tienes que estudiar más.", "Has d'estudiar més."),
            s("Tengo que trabajar mañana.", "{He|Haig} de treballar demà."),
            s("Hay que llevar paraguas.", "Cal portar paraigua."),
            s("Es necesario que vengas.", "Cal que vinguis."),
            // acabar de, tornar a
            s("Acabo de llegar.", "Acabo d'arribar."),
            s("Acabamos de comer.", "Acabem de {dinar|menjar}."),
            s("Vuelve a llover.", "Torna a ploure."),
            s("Vuelvo a empezar.", "Torno a començar."),
            // estar + gerund
            s("Estoy leyendo un libro.", "Estic llegint un llibre."),
            s("Estamos comiendo.", "Estem {dinant|menjant}."),
            s("¿Qué estás haciendo?", "Què estàs fent?"),
            // deixar de, posar-se a
            s("Ha dejado de fumar.", "Ha deixat de fumar."),
            s("Dejad de hablar.", "Deixeu de parlar."),
            s("Se puso a llorar.", "Es va posar a plorar."),
            s("Nos pusimos a reír.", "Ens vam posar a riure."),
        ),
    ),
    GuideTopic(
        concept = "Past participle agreement",
        heading = "5. Agreement of the Past Participle",
        sentences = listOf(
            s("¿Has visto a María? Sí, la he visto.", "Has vist la Maria? Sí, l'he vista."),
            s("¿Has escrito la carta? Sí, la he escrito.", "Has escrit la carta? Sí, l'he escrita."),
            s("¿Has visto la película? Sí, la he visto dos veces.", "Has vist la pel·lícula? Sí, l'he vista dues vegades."),
            s("¿Has leído el libro? Sí, lo he leído.", "Has llegit el llibre? Sí, l'he llegit."),
            s("¿Has comprado las manzanas? Sí, las he comprado.", "Has comprat les pomes? Sí, les he comprades."),
            s("¿Habéis visto las fotos? Sí, las hemos visto.", "Heu vist les fotos? Sí, les hem vistes."),
            s("¿Has abierto las ventanas? Sí, las he abierto.", "Has obert les finestres? Sí, les he obertes."),
            s("¿Has cogido las llaves? Sí, las he cogido.", "Has agafat les claus? Sí, les he agafades."),
            s("¿Has hecho los deberes? Sí, los he hecho.", "Has fet els deures? Sí, els he {fets|fet}."),
            s("¿Tienes libros? Sí, he leído muchos.", "Tens llibres? Sí, n'he {llegits|llegit} molts."),
        ),
    ),
)

val verbsPractice: Map<String, List<GuideTopic>> =
    mapOf("A1" to verbsA1, "A2" to verbsA2, "B1" to verbsB1)
