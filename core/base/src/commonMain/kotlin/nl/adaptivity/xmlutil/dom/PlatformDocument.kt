/*
 * Copyright (c) 2024-2026.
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


package nl.adaptivity.xmlutil.dom

import nl.adaptivity.xmlutil.ExperimentalXmlUtilApi
import nl.adaptivity.xmlutil.dom2.Attr
import nl.adaptivity.xmlutil.dom2.CDATASection
import nl.adaptivity.xmlutil.dom2.Comment
import nl.adaptivity.xmlutil.dom2.Document
import nl.adaptivity.xmlutil.dom2.DocumentFragment
import nl.adaptivity.xmlutil.dom2.Element
import nl.adaptivity.xmlutil.dom2.Node
import nl.adaptivity.xmlutil.dom2.ProcessingInstruction
import nl.adaptivity.xmlutil.dom2.Text

public expect interface PlatformDocument : PlatformNode

@ExperimentalXmlUtilApi
public expect val PlatformDocument.childNodes: PlatformNodeList

@ExperimentalXmlUtilApi public expect fun PlatformDocument.createElement(localName: String): PlatformElement
@ExperimentalXmlUtilApi public expect fun PlatformDocument.createDocumentFragment(): PlatformDocumentFragment
@ExperimentalXmlUtilApi public expect fun PlatformDocument.createTextNode(data: String): PlatformText
@ExperimentalXmlUtilApi public expect fun PlatformDocument.createComment(data: String): PlatformComment
@ExperimentalXmlUtilApi public expect fun PlatformDocument.createCDATASection(data: String): PlatformCDATASection
@ExperimentalXmlUtilApi public expect fun PlatformDocument.createProcessingInstruction(target: String, data: String): PlatformProcessingInstruction
@ExperimentalXmlUtilApi public expect fun PlatformDocument.createAttribute(localName: String): PlatformAttr


@Suppress("EXTENSION_SHADOWED_BY_MEMBER")
@Deprecated("Use member instead", level = DeprecationLevel.HIDDEN)
public expect fun Document.adoptNode(node: PlatformNode): Node?
