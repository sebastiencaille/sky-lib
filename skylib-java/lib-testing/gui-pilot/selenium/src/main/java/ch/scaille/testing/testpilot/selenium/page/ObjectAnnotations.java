// Licensed to the Software Freedom Conservancy (SFC) under one
// or more contributor license agreements.  See the NOTICE file
// distributed with this work for additional information
// regarding copyright ownership.  The SFC licenses this file
// to you under the Apache License, Version 2.0 (the
// "License"); you may not use this file except in compliance
// with the License.  You may obtain a copy of the License at
//
//   http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing,
// software distributed under the License is distributed on an
// "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
// KIND, either express or implied.  See the License for the
// specific language governing permissions and limitations
// under the License.

package ch.scaille.testing.testpilot.selenium.page;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

import ch.scaille.util.helpers.LambdaExt;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.support.AbstractFindByBuilder;
import org.openqa.selenium.support.ByIdOrName;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactoryFinder;
import org.openqa.selenium.support.pagefactory.AbstractAnnotations;

public class ObjectAnnotations extends AbstractAnnotations {
    private final Annotation[] annotations;
    private final String name;

    /**
     * @param annotations expected annotations an element in a Page Object
     */
    public ObjectAnnotations(String name, Annotation... annotations) {
        this.annotations = filterOutDefaults(annotations);
        this.name = name;
    }

    @Nullable
    private <A extends Annotation> A locate(Class<A> annotationClazz, Predicate<A> filter) {
        for (final var annotation : annotations) {
            if (annotation.annotationType().equals(annotationClazz) && filter.test((A)annotation)) {
                return (A) annotation;
            }
        }
        return null;
    }

    /**
     * {@inheritDoc}
     *
     * @return true if @CacheLookup annotation exists on a field
     */
    @Override
    public boolean isLookupCached() {
        return locate(CacheLookup.class, LambdaExt::trueP) != null;
    }

    /**
     * {@inheritDoc}
     *
     * <p>Looks for one of {@link org.openqa.selenium.support.FindBy}, {@link
     * org.openqa.selenium.support.FindBys} or {@link org.openqa.selenium.support.FindAll} field
     * annotations. In case no annotations provided for field, uses field name as 'id' or 'name'.
     *
     * @throws IllegalArgumentException when more than one annotation on a field provided
     */
    @Override
    public By buildBy() {
        assertValidAnnotations();
        var ans = getAns();
        if (ans == null) {
            ans = buildByFromDefault();
        }
        return ans;
    }

    @Nullable
    private By getAns() {
        for (Annotation annotation : annotations) {
            if (annotation instanceof FindBy ann && Find.UNSET_FIND_BY.equals(ann.id())) {
                continue;
            }
            AbstractFindByBuilder builder = null;
            if (annotation.annotationType().isAnnotationPresent(PageFactoryFinder.class)) {
                try {
                    builder =
                            annotation
                                    .annotationType()
                                    .getAnnotation(PageFactoryFinder.class)
                                    .value()
                                    .getDeclaredConstructor()
                                    .newInstance();
                } catch (ReflectiveOperationException e) {
                    // Fall through.
                }
            }
            if (builder != null) {
                return builder.buildIt(annotation, null);
            }
        }
        return null;
    }

    protected By buildByFromDefault() {
        return new ByIdOrName(name);
    }

    protected Annotation[] filterOutDefaults(Annotation[] annotations) {
        return Arrays.stream(annotations).filter(ann ->
                ann instanceof FindBys findBys && findBys.value().length > 0 ||
                ann instanceof FindAll findAll && findAll.value().length > 0 ||
                ann instanceof FindBy findBy && !Find.UNSET_FIND_BY.equals(findBy.id()))
                .toArray(Annotation[]::new);
    }

    protected void assertValidAnnotations() {
        final var findBys = locate(FindBys.class, ann -> ann.value().length > 0);
        final var findAll = locate(FindAll.class, ann -> ann.value().length > 0);
        final var findBy = locate(FindBy.class,  ann -> !Find.UNSET_FIND_BY.equals(ann.id()));
        if (findBys != null && findBy != null) {
            throw new IllegalArgumentException(
                    "If you use a '@FindBys' annotation, " + "you must not also use a '@FindBy' annotation");
        }
        if (findAll != null && findBy != null) {
            throw new IllegalArgumentException(
                    "If you use a '@FindAll' annotation, " + "you must not also use a '@FindBy' annotation");
        }
        if (findAll != null && findBys != null) {
            throw new IllegalArgumentException(
                    "If you use a '@FindAll' annotation, " + "you must not also use a '@FindBys' annotation");
        }
    }
}
