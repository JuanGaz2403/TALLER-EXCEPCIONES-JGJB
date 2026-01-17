package club;
import java.util.ArrayList;
import club.Socio.Tipo;

/**
 * Clase que modela un club.
 */
public class Club
{

    // -----------------------------------------------------------------
    // Constantes
    // -----------------------------------------------------------------

    /**
     * Cantidad m�xima de socios VIP que acepta el club.
     */
    public final static int MAXIMO_VIP = 3;

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------
    /**
     * Lista de socios del club.
     */
    private ArrayList<Socio> socios;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    /**
     * Constructor de la clase. <br>
     * <b>post: </b> Se inicializ� la lista de socios.
     */
    public Club( )
    {
        socios = new ArrayList<Socio>( );
    }

    // -----------------------------------------------------------------
    // M�todos
    // -----------------------------------------------------------------

    /**
     * Retorna los socios afiliados al club.
     * @return Lista de socios.
     */
    public ArrayList<Socio> darSocios( )
    {
        return socios;
    }

    /**
     * Afilia un nuevo socio al club. <br>
     * <b>pre: </b> La lista de socios está inicializada. <br>
     * <b>post: </b> Se ha afiliado un nuevo socio en el club con los datos dados.
     * @param pCedula Cédula del socio a afiliar. pCedula != null && pCedula != "".
     * @param pNombre Nombre del socio a afiliar. pNombre != null && pNombre != "".
     * @param pTipo Es el tipo de suscripción del socio. pTipo != null.
     * @throws IllegalArgumentException Si ya existe un socio con la misma cédula o si se excede el límite de socios VIP.
     */
    public void afiliarSocio(String pCedula, String pNombre, Tipo pTipo) {
        // Revisar que no haya ya un socio con la misma cédula
        Socio s = buscarSocio(pCedula);
        if (s != null) {
            throw new IllegalArgumentException("Ya existe un socio con la cédula proporcionada.");
        }
        // Revisar que no se haya alcanzado el límite de suscripciones VIP
        if (pTipo == Tipo.VIP && contarSociosVIP() >= MAXIMO_VIP) {
            throw new IllegalArgumentException("El club no acepta más socios VIP.");
        }
        // Crear y agregar el nuevo socio
        Socio nuevoSocio = new Socio(pCedula, pNombre, pTipo);
        socios.add(nuevoSocio);
    }

    /**
     * Retorna el socio con la c�dula dada. <br>
     * <b> pre:<b> La lista de socios est� inicializada.<br>
     * @param pCedulaSocio C�dula del socio buscado. pCedulaSocio != null && pCedulaSocio != "".
     * @return El socio buscado, null si el socio buscado no existe.
     */
    public Socio buscarSocio( String pCedulaSocio )
    {
        Socio elSocio = null;

        boolean encontre = false;
        int numSocios = socios.size( );
        for( int i = 0; i < numSocios && !encontre; i++ )
        {
            Socio s = socios.get( i );
            if( s.darCedula( ).equals( pCedulaSocio ) )
            {
                elSocio = s;
                encontre = true;
            }
        }

        return elSocio;
    }

    /**
     * Retorna la cantidad de socios VIP que tiene el club.<br>
     * <b> pre: </b> La lista de socios est� inicializada.
     * @return N�mero de socios VIP.
     */
    public int contarSociosVIP( )
    {
        int conteo = 0;
        for( Socio socio : socios )
        {
            if( socio.darTipo( ) == Tipo.VIP )
            {
                conteo++;
            }
        }
        return conteo;
    }

    /**
     * Retorna la lista de autorizados del socio con la c�dula dada.<br>
     * <b> pre: </b> La lista de socios est� inicializada.<br>
     * El socio buscado existe.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de autorizados del socio.
     */
    public ArrayList<String> darAutorizadosSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        ArrayList<String> autorizados = new ArrayList<String>( );

        autorizados.add( s.darNombre( ) );
        autorizados.addAll( s.darAutorizados( ) );

        return autorizados;
    }

    /**
     * Agrega una nueva persona autorizada por el socio con la c�dula dada. <br>
     * <b>pre:<b/> El socio con la c�dula dada existe. <b>post: </b> Se agreg� el nuevo autorizado.
     * @param pCedulaSocio La c�dula del socio al cual se va a agregar el autorizado. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreAutorizado El nombre de la persona a autorizar. pNombreAutorizado != null && pNombreAutorizado != "".
     * @throws IllegalArgumentException Si no existe un socio con la cédula proporcionada.
     */
    public void agregarAutorizadoSocio(String pCedulaSocio, String pNombreAutorizado) {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new IllegalArgumentException("No existe un socio con la cédula proporcionada.");
        }
        s.agregarAutorizado(pNombreAutorizado);
    }

    /**
     * Elimina la persona autorizada por el socio con la c�dula dada.
     * @param pCedulaSocio La c�dula del socio que autoriz� a la persona a eliminar.pCedulaSocio!= null && pCedulaSocio! ""
     * @param pNombreAutorizado El nombre del autorizado a eliminar. pNombreAutorizado!= null && pNombreAutorizado!=""
     *
     */
    public void eliminarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        s.eliminarAutorizado( pNombreAutorizado );
    }

    /**
     * Registra un consumo a un socio o a su autorizado. <br>
     * <b>post: </b> Se agreg� una nueva factura al vector del socio.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreCliente El nombre la persona que realiz� en consumo. pNombreCliente != null && pNombreCliente != "".
     * @param pConcepto El concepto del consumo. pConcepto != null && pConcepto != "".
     * @param pValor El valor del consumo. pValor >= 0.
     * @throws IllegalArgumentException Si no existe un socio con la cédula proporcionada.
     */
    public void registrarConsumo(String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor) {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new IllegalArgumentException("No existe un socio con la cédula proporcionada.");
        }
        s.registrarConsumo(pNombreCliente, pConcepto, pValor);
    }

    /**
     * Retorna la lista de facturas de un socio. <br>
     * <b>pre:<b> Existe el socio con la c�dula dada.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de facturas del socio.
     */
    public ArrayList<Factura> darFacturasSocio( String pCedulaSocio )
    {
        return buscarSocio( pCedulaSocio ).darFacturas( );
    }
    /**
     * Realiza el pago de la factura de un socio. <br>
     * <b>post: </b> Se borr� la factura del vector del socio. <br>
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pFacturaIndice El �ndice de la factura a pagar. pFacturaIndice >= 0.
     * @throws IllegalArgumentException Si no existe un socio con la cédula proporcionada o si el índice de la factura es inválido.
     */
    public void pagarFacturaSocio(String pCedulaSocio, int pFacturaIndice) {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new IllegalArgumentException("No existe un socio con la cédula proporcionada.");
        }
        s.pagarFactura(pFacturaIndice);
    }

    /**
     * Aumenta los fondos de un socio en la cantidad dada. <br>
     * <b>post: </b> Los fondos del socio aumentaron en el valor especificado.
     * @param pCedulaSocio La c�dula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pValor Valor por el cual se desean aumentar los fondos. pValor >= 0.
     * @throws IllegalArgumentException Si no existe un socio con la cédula proporcionada.
     */
    public void aumentarFondosSocio(String pCedulaSocio, double pValor) {
        Socio s = buscarSocio(pCedulaSocio);
        if (s == null) {
            throw new IllegalArgumentException("No existe un socio con la cédula proporcionada.");
        }
        s.aumentarFondos(pValor);
    }

    /**
     * Calcula el total de consumos de un socio por su cédula. <br>
     * <b>pre: </b> La lista de socios está inicializada. <br>
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return El total de consumos del socio. Si no existe el socio, lanza una excepción.
     */
    public double calcularTotalConsumosSocio(String pCedulaSocio) {
        Socio socio = buscarSocio(pCedulaSocio);
        if (socio == null) {
            throw new IllegalArgumentException("No existe un socio con la cédula proporcionada.");
        }
        return socio.calcularTotalConsumos();
    }

    /**
     * Verifica si un socio puede ser eliminado del club. <br>
     * <b>pre: </b> La lista de socios está inicializada. <br>
     * @param pCedulaSocio La cédula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return Un mensaje indicando si el socio puede ser eliminado o la razón por la cual no puede ser eliminado.
     */
    public String sePuedeEliminarSocio(String pCedulaSocio) {
        Socio socio = buscarSocio(pCedulaSocio);
        if (socio == null) {
            return "No existe un socio con la cédula proporcionada.";
        }
        return socio.puedeSerEliminado();
    }

    // -----------------------------------------------------------------
    // M�todos de Extensi�n
    // -----------------------------------------------------------------

    /**
     * Extensi�n 1.
     * @return Resultado extensi�n 1.
     */
    public String metodo1( )
    {
        return "respuesta1";
    }

    /**
     * Extensi�n 2.
     * @return Resultado extensi�n 2.
     */
    public String metodo2( )
    {
        return "respuesta2";
    }
}