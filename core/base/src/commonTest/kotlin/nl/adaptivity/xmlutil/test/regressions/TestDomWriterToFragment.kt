/*
 * Copyright (c) 2026.
 *
 * This file is part of xmlutil.
 *
 * This file is licenced to you under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance
 * with the License.  You should have  received a copy of the license
 * with the source distribution. Alternatively, you may obtain a copy
 * of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
 * implied.  See the License for the specific language governing
 * permissions and limitations under the License.
 */

package nl.adaptivity.xmlutil.test.regressions

import nl.adaptivity.xmlutil.dom.PlatformDocument
import nl.adaptivity.xmlutil.dom.childNodes
import nl.adaptivity.xmlutil.dom.createDocument
import nl.adaptivity.xmlutil.dom.createDocumentFragment
import nl.adaptivity.xmlutil.dom.get
import nl.adaptivity.xmlutil.dom.length
import nl.adaptivity.xmlutil.dom2.nodeName
import nl.adaptivity.xmlutil.dom2.textContent
import nl.adaptivity.xmlutil.writeSimpleElement
import nl.adaptivity.xmlutil.xmlStreaming
import kotlin.test.Test
import kotlin.test.assertEquals

class TestDomWriterToFragment {

    @Test
    fun testNewWriterForPlatformDom() {
        val doc: PlatformDocument = xmlStreaming.platformDOMImplementation.createDocument(null, null, null)

        val documentFragment = doc.createDocumentFragment()
        val out = xmlStreaming.newWriter(documentFragment)
        assertEquals(0, documentFragment.childNodes.length)
        out.writeSimpleElement(null,"test", null, "value")

        assertEquals(1, documentFragment.childNodes.length)
        val child = documentFragment.childNodes[0]!!
        val dom2 = xmlStreaming.genericDomImplementation.createDocument(null, null, null)
        val child2 = dom2.importNode(child, true)
        assertEquals("test", child2.nodeName)
        assertEquals("value", child2.textContent)
    }

    @Test
    fun testNewWriterForGenericDom() {
        val doc = xmlStreaming.genericDomImplementation.createDocument(null, null, null)

        val documentFragment = doc.createDocumentFragment()
        val out = xmlStreaming.newWriter(documentFragment)
        assertEquals(0, documentFragment.childNodes.length)
        out.writeSimpleElement(null,"test", null, "value")

        assertEquals(1, documentFragment.childNodes.length)
        val child2 = documentFragment.getChildNodes()[0]!!

        assertEquals("test", child2.nodeName)
        assertEquals("value", child2.textContent)
    }

}
