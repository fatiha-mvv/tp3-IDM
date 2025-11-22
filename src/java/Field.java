/**
 */
package java;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Field</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link java.Field#getNom <em>Nom</em>}</li>
 *   <li>{@link java.Field#getType <em>Type</em>}</li>
 *   <li>{@link java.Field#getVisibilite <em>Visibilite</em>}</li>
 * </ul>
 *
 * @see java.JavaPackage#getField()
 * @model
 * @generated
 */
public interface Field extends JavaElement {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see java.JavaPackage#getField_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link java.Field#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see #setType(String)
	 * @see java.JavaPackage#getField_Type()
	 * @model
	 * @generated
	 */
	String getType();

	/**
	 * Sets the value of the '{@link java.Field#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see #getType()
	 * @generated
	 */
	void setType(String value);

	/**
	 * Returns the value of the '<em><b>Visibilite</b></em>' attribute.
	 * The literals are from the enumeration {@link java.Listevisibilite}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Visibilite</em>' attribute.
	 * @see java.Listevisibilite
	 * @see #setVisibilite(Listevisibilite)
	 * @see java.JavaPackage#getField_Visibilite()
	 * @model
	 * @generated
	 */
	Listevisibilite getVisibilite();

	/**
	 * Sets the value of the '{@link java.Field#getVisibilite <em>Visibilite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Visibilite</em>' attribute.
	 * @see java.Listevisibilite
	 * @see #getVisibilite()
	 * @generated
	 */
	void setVisibilite(Listevisibilite value);

} // Field
