/**
 */
package java.impl;

import java.JavaPackage;
import java.Listevisibilite;
import java.Methode;
import java.Parametre;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Methode</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link java.impl.MethodeImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link java.impl.MethodeImpl#getRetour <em>Retour</em>}</li>
 *   <li>{@link java.impl.MethodeImpl#getVisibilite <em>Visibilite</em>}</li>
 *   <li>{@link java.impl.MethodeImpl#getParametres <em>Parametres</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MethodeImpl extends JavaElementImpl implements Methode {
	/**
	 * The default value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected String nom = NOM_EDEFAULT;

	/**
	 * The default value of the '{@link #getRetour() <em>Retour</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRetour()
	 * @generated
	 * @ordered
	 */
	protected static final String RETOUR_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRetour() <em>Retour</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRetour()
	 * @generated
	 * @ordered
	 */
	protected String retour = RETOUR_EDEFAULT;

	/**
	 * The default value of the '{@link #getVisibilite() <em>Visibilite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVisibilite()
	 * @generated
	 * @ordered
	 */
	protected static final Listevisibilite VISIBILITE_EDEFAULT = Listevisibilite.PUBLIC;

	/**
	 * The cached value of the '{@link #getVisibilite() <em>Visibilite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVisibilite()
	 * @generated
	 * @ordered
	 */
	protected Listevisibilite visibilite = VISIBILITE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getParametres() <em>Parametres</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getParametres()
	 * @generated
	 * @ordered
	 */
	protected EList<Parametre> parametres;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MethodeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return JavaPackage.Literals.METHODE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNom() {
		return nom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNom(String newNom) {
		String oldNom = nom;
		nom = newNom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, JavaPackage.METHODE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRetour() {
		return retour;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRetour(String newRetour) {
		String oldRetour = retour;
		retour = newRetour;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, JavaPackage.METHODE__RETOUR, oldRetour, retour));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Listevisibilite getVisibilite() {
		return visibilite;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVisibilite(Listevisibilite newVisibilite) {
		Listevisibilite oldVisibilite = visibilite;
		visibilite = newVisibilite == null ? VISIBILITE_EDEFAULT : newVisibilite;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, JavaPackage.METHODE__VISIBILITE, oldVisibilite, visibilite));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Parametre> getParametres() {
		if (parametres == null) {
			parametres = new EObjectContainmentEList<Parametre>(Parametre.class, this, JavaPackage.METHODE__PARAMETRES);
		}
		return parametres;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case JavaPackage.METHODE__PARAMETRES:
				return ((InternalEList<?>)getParametres()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case JavaPackage.METHODE__NOM:
				return getNom();
			case JavaPackage.METHODE__RETOUR:
				return getRetour();
			case JavaPackage.METHODE__VISIBILITE:
				return getVisibilite();
			case JavaPackage.METHODE__PARAMETRES:
				return getParametres();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case JavaPackage.METHODE__NOM:
				setNom((String)newValue);
				return;
			case JavaPackage.METHODE__RETOUR:
				setRetour((String)newValue);
				return;
			case JavaPackage.METHODE__VISIBILITE:
				setVisibilite((Listevisibilite)newValue);
				return;
			case JavaPackage.METHODE__PARAMETRES:
				getParametres().clear();
				getParametres().addAll((Collection<? extends Parametre>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case JavaPackage.METHODE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case JavaPackage.METHODE__RETOUR:
				setRetour(RETOUR_EDEFAULT);
				return;
			case JavaPackage.METHODE__VISIBILITE:
				setVisibilite(VISIBILITE_EDEFAULT);
				return;
			case JavaPackage.METHODE__PARAMETRES:
				getParametres().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case JavaPackage.METHODE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case JavaPackage.METHODE__RETOUR:
				return RETOUR_EDEFAULT == null ? retour != null : !RETOUR_EDEFAULT.equals(retour);
			case JavaPackage.METHODE__VISIBILITE:
				return visibilite != VISIBILITE_EDEFAULT;
			case JavaPackage.METHODE__PARAMETRES:
				return parametres != null && !parametres.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (Nom: ");
		result.append(nom);
		result.append(", retour: ");
		result.append(retour);
		result.append(", Visibilite: ");
		result.append(visibilite);
		result.append(')');
		return result.toString();
	}

} //MethodeImpl
