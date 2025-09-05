package com.miguel.busquedalibros.repository;

import com.miguel.busquedalibros.model.Libro;

import java.util.ArrayList;
import java.util.List;

public class LibroRepository {
    private static LibroRepository instancia;
    private List<Libro> listaLibros;

    private LibroRepository() {
        listaLibros = new ArrayList<>();

        listaLibros.add(new Libro("El Quijote", "Miguel de Cervantes",
                "Considerada la primera novela moderna y una de las más influyentes de la literatura universal. Narra las aventuras de Alonso Quijano, un hidalgo que enloquece leyendo libros de caballería y decide convertirse en el caballero Don Quijote de la Mancha. Junto a su fiel escudero Sancho Panza, se enfrenta a molinos de viento, nobles, labradores y toda clase de situaciones que ponen en evidencia la delgada línea entre la realidad y la ficción.",
                863, "Novela"));

        listaLibros.add(new Libro("Cien años de soledad", "Gabriel García Márquez",
                "Relata la historia de la familia Buendía a lo largo de siete generaciones en el mítico pueblo de Macondo. Con una narrativa que mezcla lo cotidiano con lo fantástico, García Márquez retrata los grandes temas de la soledad, el poder, el amor y la muerte. Es la obra más representativa del realismo mágico y un clásico de la literatura latinoamericana.",
                471, "Realismo mágico"));

        listaLibros.add(new Libro("El Principito", "Antoine de Saint-Exupéry",
                "Una obra poética y filosófica disfrazada de cuento infantil. Narra el encuentro entre un piloto perdido en el desierto y un niño proveniente de otro planeta. A través de su mirada inocente, el principito reflexiona sobre la amistad, el amor, la pérdida y lo verdaderamente esencial en la vida, que a menudo es invisible a los ojos.",
                96, "Fábula"));

        listaLibros.add(new Libro("1984", "George Orwell",
                "Novela distópica que describe un futuro sombrío donde el Gran Hermano vigila cada movimiento de los ciudadanos. La historia de Winston Smith expone la manipulación de la información, la represión política y la pérdida de la libertad individual. Es un retrato atemporal del poder totalitario y una advertencia contra la opresión.",
                328, "Distopía"));

        listaLibros.add(new Libro("Fahrenheit 451", "Ray Bradbury",
                "En un mundo donde leer está prohibido y los libros son quemados por los bomberos, Guy Montag comienza a cuestionar su papel en la sociedad. La novela es una poderosa metáfora sobre la censura, el conformismo y el valor del conocimiento frente a una cultura dominada por la superficialidad y la tecnología.",
                249, "Ciencia ficción"));

        listaLibros.add(new Libro("Matar a un ruiseñor", "Harper Lee",
                "Ambientada en el sur de los Estados Unidos durante la Gran Depresión, esta novela narra la historia de Scout Finch, una niña que presencia el juicio de un hombre negro acusado injustamente de violar a una mujer blanca. A través de los ojos de Scout, se exploran temas de racismo, justicia y moralidad.",
                384, "Novela social"));

        listaLibros.add(new Libro("Orgullo y prejuicio", "Jane Austen",
                "Una de las novelas románticas más famosas de todos los tiempos. Relata la historia de Elizabeth Bennet, una joven inteligente y decidida que desafía las convenciones sociales de su época. Su relación con el orgulloso señor Darcy explora los prejuicios de clase y género en la Inglaterra del siglo XIX.",
                279, "Romántica"));

        listaLibros.add(new Libro("Crimen y castigo", "Fiódor Dostoyevski",
                "La obra sigue a Rodión Raskólnikov, un estudiante empobrecido que asesina a una usurera. La novela profundiza en la psicología del protagonista, su culpa, sus justificaciones y su búsqueda de redención. Es un viaje intenso hacia las profundidades del alma humana y una reflexión sobre la moralidad y la justicia.",
                671, "Filosófica"));

        listaLibros.add(new Libro("La metamorfosis", "Franz Kafka",
                "Gregor Samsa, un joven viajante, despierta una mañana convertido en un enorme insecto. A partir de ese momento, la relación con su familia se deteriora hasta la completa alienación. La novela plantea metáforas sobre la incomunicación, la soledad y la condición humana en un estilo profundamente existencialista.",
                201, "Existencialismo"));

        listaLibros.add(new Libro("Don Juan Tenorio", "José Zorrilla",
                "Clásico del teatro romántico español. Narra las aventuras amorosas y los duelos de Don Juan, un joven arrogante y seductor que desafía las normas sociales y religiosas de su tiempo. La obra combina drama, humor y reflexión moral sobre el destino, el pecado y la redención.",
                192, "Teatro"));

        listaLibros.add(new Libro("La Odisea", "Homero",
                "Uno de los poemas épicos más importantes de la literatura universal. Relata el largo viaje de regreso de Ulises a Ítaca tras la Guerra de Troya. Enfrentándose a cíclopes, sirenas, dioses y tempestades, el héroe lucha no solo contra enemigos externos, sino también contra sus propios miedos y debilidades.",
                541, "Épica"));

        listaLibros.add(new Libro("La Ilíada", "Homero",
                "Este poema épico narra los acontecimientos finales de la Guerra de Troya, centrándose en la ira de Aquiles y su enfrentamiento con Héctor. Más allá de las batallas, la obra aborda temas como el honor, la gloria y el destino inevitable de los hombres frente a los designios de los dioses.",
                704, "Épica"));

        listaLibros.add(new Libro("Divina Comedia", "Dante Alighieri",
                "Una de las cumbres de la literatura mundial. Dante emprende un viaje espiritual guiado por Virgilio y Beatriz a través del Infierno, el Purgatorio y el Paraíso. La obra es una alegoría sobre la vida, el pecado y la redención, cargada de simbolismo teológico, filosófico y poético.",
                798, "Poesía épica"));

        listaLibros.add(new Libro("Hamlet", "William Shakespeare",
                "Tragedia sobre el príncipe de Dinamarca que busca vengar la muerte de su padre a manos de su tío. La obra explora la locura, la indecisión, la traición y la venganza. Es considerada una de las piezas teatrales más influyentes de la historia por su profundidad psicológica y filosófica.",
                320, "Teatro"));

        listaLibros.add(new Libro("Macbeth", "William Shakespeare",
                "La historia de un noble escocés cuya ambición desmedida, alimentada por las profecías de unas brujas y la influencia de su esposa, lo lleva a cometer un regicidio. La tragedia es una reflexión sobre el poder, la culpa y la corrupción del alma humana.",
                304, "Teatro"));

        listaLibros.add(new Libro("Romeo y Julieta", "William Shakespeare",
                "El romance trágico más famoso de la historia. Dos jóvenes de familias rivales se enamoran profundamente, desafiando a sus padres y al destino. Su historia se convierte en un símbolo universal del amor imposible y del costo de los odios heredados.",
                288, "Romántica"));

        listaLibros.add(new Libro("Los miserables", "Victor Hugo",
                "Novela monumental que sigue la vida de Jean Valjean, un exconvicto que busca redención en una Francia convulsa por la miseria y la revolución. Entretejida con decenas de personajes, la obra es una denuncia social y una reflexión sobre la justicia, la fe y la esperanza.",
                1463, "Histórica"));

        listaLibros.add(new Libro("El Conde de Montecristo", "Alexandre Dumas",
                "Edmond Dantès es traicionado y encarcelado injustamente. Tras escapar de prisión, encuentra un tesoro y jura vengarse de quienes lo traicionaron. La novela es una historia de justicia, venganza y perdón, llena de giros inesperados y aventuras.",
                1276, "Aventura"));

        listaLibros.add(new Libro("Los tres mosqueteros", "Alexandre Dumas",
                "Las peripecias de D'Artagnan y los inseparables Athos, Porthos y Aramis en la Francia del siglo XVII. Una historia de amistad, honor y valentía que mezcla conspiraciones políticas con emocionantes duelos de espada.",
                704, "Aventura"));

        listaLibros.add(new Libro("Drácula", "Bram Stoker",
                "El clásico del vampirismo moderno. El conde Drácula, un noble de Transilvania, busca extender su maldición en Inglaterra. La novela combina terror, romance y superstición en una atmósfera gótica que definió el mito del vampiro en la cultura popular.",
                488, "Terror"));

        listaLibros.add(new Libro("Frankenstein", "Mary Shelley",
                "Víctor Frankenstein, un joven científico, logra dar vida a una criatura creada a partir de restos humanos. Sin embargo, horrorizado por su propia creación, la rechaza. La novela plantea preguntas sobre los límites de la ciencia, la responsabilidad y lo que significa ser humano.",
                280, "Terror"));

        listaLibros.add(new Libro("Alicia en el país de las maravillas", "Lewis Carroll",
                "La pequeña Alicia cae en una madriguera de conejo y entra en un mundo fantástico lleno de personajes extravagantes y absurdos. La novela explora la lógica, la identidad y la imaginación en un universo surrealista y lleno de juegos lingüísticos.",
                200, "Fantasía"));

        listaLibros.add(new Libro("El señor de los anillos", "J.R.R. Tolkien",
                "Trilogía épica que narra la lucha contra Sauron, el Señor Oscuro, quien busca recuperar el Anillo Único para dominar la Tierra Media. Con decenas de personajes memorables, razas fantásticas y batallas legendarias, la obra es un pilar de la literatura fantástica moderna.",
                1200, "Fantasía épica"));

        listaLibros.add(new Libro("El hobbit", "J.R.R. Tolkien",
                "Precuela de El señor de los anillos. Bilbo Bolsón, un hobbit tranquilo, es arrastrado a una aventura inesperada junto a un grupo de enanos para recuperar un tesoro custodiado por el dragón Smaug. Una historia de valentía, amistad y autodescubrimiento.",
                310, "Fantasía"));

        listaLibros.add(new Libro("Harry Potter y la piedra filosofal", "J.K. Rowling",
                "El inicio de la saga del joven mago. Harry descubre que es un mago en su undécimo cumpleaños y comienza sus estudios en Hogwarts, donde enfrentará peligros, descubrirá secretos y encontrará amigos inseparables.",
                309, "Fantasía"));

        listaLibros.add(new Libro("Harry Potter y la cámara secreta", "J.K. Rowling",
                "En su segundo año en Hogwarts, Harry se enfrenta al misterio de una voz que solo él escucha y a ataques que petrifican a sus compañeros. La Cámara de los Secretos ha sido abierta, y un antiguo mal amenaza a la escuela.",
                341, "Fantasía"));

        listaLibros.add(new Libro("Harry Potter y el prisionero de Azkaban", "J.K. Rowling",
                "Harry descubre que un peligroso convicto, Sirius Black, ha escapado de Azkaban y parece estar tras él. Con ayuda de nuevos personajes como Remus Lupin y criaturas como los dementores, Harry enfrenta verdades ocultas sobre su pasado.",
                435, "Fantasía"));

        listaLibros.add(new Libro("El alquimista", "Paulo Coelho",
                "La historia de Santiago, un joven pastor andaluz que emprende un viaje en busca de un tesoro en Egipto. A lo largo de su travesía, descubrirá que el verdadero tesoro está en seguir los sueños del corazón y escuchar las señales del universo.",
                208, "Filosófica"));

        listaLibros.add(new Libro("Ensayo sobre la ceguera", "José Saramago",
                "Una extraña epidemia de ceguera se expande por una ciudad, sumiéndola en el caos y el colapso social. A través de una prosa única y sin apenas puntuación, Saramago explora la fragilidad de la civilización, la crueldad y la esperanza en tiempos de crisis.",
                352, "Filosófica"));

        listaLibros.add(new Libro("Rayuela", "Julio Cortázar",
                "Novela experimental que rompe con las estructuras tradicionales. Puede leerse en orden lineal o siguiendo un tablero de direcciones propuesto por el autor. Con escenarios que van de París a Buenos Aires, la obra explora el amor, el arte, la filosofía y la búsqueda de sentido.",
                600, "Vanguardista"));
    }

    public List<Libro> getListaLibros() {
        return new ArrayList<>(listaLibros); // devuelve una copia para no modificar la original
    }
    public static LibroRepository getInstance() {
        if (instancia == null) instancia = new LibroRepository();
        return instancia;
    }

    public Libro buscarLibro(String titulo) {
        for (Libro l : listaLibros) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) return l;
        }
        return null;
    }
}
