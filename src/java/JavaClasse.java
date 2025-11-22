/**
 */
package java;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Classe</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link java.JavaClasse#getNom <em>Nom</em>}</li>
 *   <li>{@link java.JavaClasse#getChamps <em>Champs</em>}</li>
 *   <li>{@link java.JavaClasse#getMethodes <em>Methodes</em>}</li>
 * </ul>
 *
 * @see java.JavaPackage#getJavaClasse()
 * @model
 * @generated
 */
public interface JavaClasse extends JavaElement {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see java.JavaPackage#getJavaClasse_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link java.JavaClasse#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Champs</b></em>' containment reference list.
	 * The list contents are of type {@link java.Field}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Champs</em>' containment reference list.
	 * @see java.JavaPackage#getJavaClasse_Champs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Field> getChamps();

	/**
	 * Returns the value of the '<em><b>Methodes</b></em>' containment reference list.
	 * The list contents are of type {@link java.Methode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Methodes</em>' containment reference list.
	 * @see java.JavaPackage#getJavaClasse_Methodes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Methode> getMethodes();

} // JavaClasse
