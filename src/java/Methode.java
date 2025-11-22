/**
 */
package java;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Methode</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link java.Methode#getNom <em>Nom</em>}</li>
 *   <li>{@link java.Methode#getRetour <em>Retour</em>}</li>
 *   <li>{@link java.Methode#getVisibilite <em>Visibilite</em>}</li>
 *   <li>{@link java.Methode#getParametres <em>Parametres</em>}</li>
 * </ul>
 *
 * @see java.JavaPackage#getMethode()
 * @model
 * @generated
 */
public interface Methode extends JavaElement {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see java.JavaPackage#getMethode_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link java.Methode#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Retour</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Retour</em>' attribute.
	 * @see #setRetour(String)
	 * @see java.JavaPackage#getMethode_Retour()
	 * @model
	 * @generated
	 */
	String getRetour();

	/**
	 * Sets the value of the '{@link java.Methode#getRetour <em>Retour</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Retour</em>' attribute.
	 * @see #getRetour()
	 * @generated
	 */
	void setRetour(String value);

	/**
	 * Returns the value of the '<em><b>Visibilite</b></em>' attribute.
	 * The literals are from the enumeration {@link java.Listevisibilite}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Visibilite</em>' attribute.
	 * @see java.Listevisibilite
	 * @see #setVisibilite(Listevisibilite)
	 * @see java.JavaPackage#getMethode_Visibilite()
	 * @model
	 * @generated
	 */
	Listevisibilite getVisibilite();

	/**
	 * Sets the value of the '{@link java.Methode#getVisibilite <em>Visibilite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Visibilite</em>' attribute.
	 * @see java.Listevisibilite
	 * @see #getVisibilite()
	 * @generated
	 */
	void setVisibilite(Listevisibilite value);

	/**
	 * Returns the value of the '<em><b>Parametres</b></em>' containment reference list.
	 * The list contents are of type {@link java.Parametre}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Parametres</em>' containment reference list.
	 * @see java.JavaPackage#getMethode_Parametres()
	 * @model containment="true"
	 * @generated
	 */
	EList<Parametre> getParametres();

} // Methode
