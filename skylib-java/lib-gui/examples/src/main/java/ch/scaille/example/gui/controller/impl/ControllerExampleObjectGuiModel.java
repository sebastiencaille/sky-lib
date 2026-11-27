package ch.scaille.example.gui.controller.impl;

import jakarta.annotation.Generated;

import java.util.Arrays;

import ch.scaille.gui.mvc.GuiModel;
import ch.scaille.gui.mvc.IObjectGuiModel;
import ch.scaille.javabeans.IComponentBinding;
import ch.scaille.javabeans.IComponentLink;
import ch.scaille.javabeans.IComponentChangeSource;
import ch.scaille.javabeans.properties.AbstractProperty;
import ch.scaille.javabeans.properties.Configuration;

import ch.scaille.javabeans.persisters.ObjectHolder;
import ch.scaille.javabeans.persisters.Persisters;

import ch.scaille.javabeans.properties.BooleanProperty;
import ch.scaille.javabeans.properties.ObjectProperty;
import ch.scaille.javabeans.properties.IntProperty;
import ch.scaille.javabeans.properties.MapProperty;

@Generated(value = "ch.scaille.gui.maven.LibGuiGeneratorMojo", date = "2026-11-22 16:38", comments = "maven plugin")

public class ControllerExampleObjectGuiModel extends GuiModel implements IObjectGuiModel<ch.scaille.example.gui.controller.impl.ControllerExampleObject> {
   
    private final ObjectHolder<ch.scaille.example.gui.controller.impl.ControllerExampleObject> currentObjectProvider = new ObjectHolder<>();

	public static final String BOOLEAN_PROP = "BooleanProp";
	
	public static final String INT_PROP = "IntProp";
	
	public static final String AMAP_ATTRIBUTE = "AMapAttribute";
	
	public static final String STRING_PROP = "StringProp";
	
	public static final String TEST_OBJECT_PROP = "TestObjectProp";
	
	

	protected final BooleanProperty booleanPropProperty;
	protected final IntProperty intPropProperty;
	protected final MapProperty<java.lang.String, java.lang.String> aMapAttributeProperty;
	protected final ObjectProperty<java.lang.String> stringPropProperty;
	protected final ObjectProperty<ch.scaille.example.gui.TestObject> testObjectPropProperty;
	
	
	protected final AbstractProperty[] allProperties;
	
    public ControllerExampleObjectGuiModel(final String prefix, ModelConfiguration.ModelConfigurationBuilder config) {
		super(config.ifNotSet(modelConfiguration -> GuiModel.createErrorProperty(prefix + "ControllerExampleObject-Error", modelConfiguration)));
		booleanPropProperty = new BooleanProperty(prefix + BOOLEAN_PROP, this).configureTyped(
			Configuration.persistent(currentObjectProvider, Persisters.persister(ControllerExampleObject::isBooleanProp, ControllerExampleObject::setBooleanProp)),
			implicitConverters(ControllerExampleObject.class, BOOLEAN_PROP, java.lang.Boolean.class));
		intPropProperty = new IntProperty(prefix + INT_PROP, this).configureTyped(
			Configuration.persistent(currentObjectProvider, Persisters.persister(ControllerExampleObject::getIntProp, ControllerExampleObject::setIntProp)),
			implicitConverters(ControllerExampleObject.class, INT_PROP, java.lang.Integer.class));
		aMapAttributeProperty = new MapProperty<java.lang.String, java.lang.String>(prefix + AMAP_ATTRIBUTE, this).configureTyped(
			Configuration.persistent(currentObjectProvider, Persisters.persister(ControllerExampleObject::getAMapAttribute, ControllerExampleObject::setAMapAttribute)),
			implicitConverters(ControllerExampleObject.class, AMAP_ATTRIBUTE, java.util.Map.class));
		stringPropProperty = new ObjectProperty<java.lang.String>(prefix + STRING_PROP, this, null).configureTyped(
			Configuration.persistent(currentObjectProvider, Persisters.persister(ControllerExampleObject::getStringProp, ControllerExampleObject::setStringProp)),
			implicitConverters(ControllerExampleObject.class, STRING_PROP, java.lang.String.class));
		testObjectPropProperty = new ObjectProperty<ch.scaille.example.gui.TestObject>(prefix + TEST_OBJECT_PROP, this, null).configureTyped(
			Configuration.persistent(currentObjectProvider, Persisters.persister(ControllerExampleObject::getTestObjectProp, ControllerExampleObject::setTestObjectProp)),
			implicitConverters(ControllerExampleObject.class, TEST_OBJECT_PROP, ch.scaille.example.gui.TestObject.class));
		
		allProperties = new AbstractProperty[]{booleanPropProperty, intPropProperty, aMapAttributeProperty, stringPropProperty, testObjectPropProperty};
    }
            
    public ControllerExampleObjectGuiModel(ModelConfiguration.ModelConfigurationBuilder config) {
    	this("", config);
    }

	public Class<?> getContainerClass() {
		return ch.scaille.example.gui.controller.impl.ControllerExampleObject.class;
	}

	public BooleanProperty getBooleanPropProperty() {
	    return booleanPropProperty;
	}
	public IntProperty getIntPropProperty() {
	    return intPropProperty;
	}
	public MapProperty<java.lang.String, java.lang.String> getAMapAttributeProperty() {
	    return aMapAttributeProperty;
	}
	public ObjectProperty<java.lang.String> getStringPropProperty() {
	    return stringPropProperty;
	}
	public ObjectProperty<ch.scaille.example.gui.TestObject> getTestObjectPropProperty() {
	    return testObjectPropProperty;
	}
	

    @Override
    public void load() {
    	try {
    		getPropertySupport().transmitChangesOnlyToComponent();
			Arrays.stream(allProperties).forEach(p -> p.load(this));
		} finally {
			getPropertySupport().transmitChangesBothWays();
		}
    }

    @Override
    public void save() {
		Arrays.stream(allProperties).forEach(AbstractProperty::save);
    }

    @Override
    public void setCurrentObject(final ch.scaille.example.gui.controller.impl.ControllerExampleObject value) {
        currentObjectProvider.setObject(value);
    }

    public IComponentBinding<ch.scaille.example.gui.controller.impl.ControllerExampleObject> loadBinding() {
        return new IComponentBinding<>() {
        
            @Override
            public void addComponentValueChangeListener(final IComponentLink<ch.scaille.example.gui.controller.impl.ControllerExampleObject> link) {
                // nope
            }
            
            @Override
			public void removeComponentValueChangeListener() {
				  // nope
			}
            
            @Override
            public void setComponentValue(final IComponentChangeSource source, final ch.scaille.example.gui.controller.impl.ControllerExampleObject value) {
                if (value != null) {
                    setCurrentObject(value);
                    load();
                }
            }
        };
    }
}
