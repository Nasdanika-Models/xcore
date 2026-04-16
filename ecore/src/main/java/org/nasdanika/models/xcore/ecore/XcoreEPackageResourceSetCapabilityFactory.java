package org.nasdanika.models.xcore.ecore;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.xcore.XcorePackage;
import org.nasdanika.capability.emf.EPackageCapabilityFactory;

public class XcoreEPackageResourceSetCapabilityFactory extends EPackageCapabilityFactory {

	@Override
	protected EPackage getEPackage() {
		return XcorePackage.eINSTANCE;
	}

	@Override
	protected URI getDocumentationURI() {
		return URI.createURI("https://xcore.models.nasdanika.org/");
	}

}
