import org.nasdanika.capability.CapabilityFactory;
import org.nasdanika.models.xcore.ecore.ECoreGenXcoreProcessorsCapabilityFactory;
import org.nasdanika.models.xcore.ecore.XcoreEPackageResourceSetCapabilityFactory;

module org.nasdanika.models.xcore.ecore {
		
	requires transitive org.nasdanika.models.ecore.graph;
	requires org.eclipse.emf.common;
	requires org.eclipse.emf.ecore.xcore;
	requires org.eclipse.emf.codegen.ecore;
	
	exports org.nasdanika.models.xcore.ecore;
	opens org.nasdanika.models.xcore.ecore; // For loading resources

	provides CapabilityFactory with	
		ECoreGenXcoreProcessorsCapabilityFactory,
		XcoreEPackageResourceSetCapabilityFactory; 		
	
}
