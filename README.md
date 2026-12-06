<div align="center">

<img src="library-animation.svg" alt="Enterprise Library Management System animation" width="100%"/>
<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 900 440" width="900" height="440" role="img" aria-label="Animated library scene" xmlns:c2pa="http://c2pa.org/manifest">
<title>Library Management System</title>
<defs>
<linearGradient id="wall" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#3b2a20"/><stop offset="1" stop-color="#5a4030"/></linearGradient>
<linearGradient id="floor" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#7a5232"/><stop offset="1" stop-color="#4a2f1b"/></linearGradient>
<linearGradient id="ray" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="#ffe9a8" stop-opacity=".55"/><stop offset="1" stop-color="#ffe9a8" stop-opacity="0"/></linearGradient>
<radialGradient id="glow"><stop offset="0" stop-color="#ffd27a" stop-opacity=".9"/><stop offset="1" stop-color="#ffd27a" stop-opacity="0"/></radialGradient>
</defs>
<style>
.pop{transform-box:fill-box;transform-origin:50% 100%;animation:pop 6s ease-in-out infinite}
@keyframes pop{0%,8%,100%{transform:translateY(0)}4%{transform:translateY(-7px)}}
.dust{animation:dust 9s linear infinite}
@keyframes dust{0%{transform:translate(0,0);opacity:0}15%{opacity:.8}85%{opacity:.8}100%{transform:translate(40px,-120px);opacity:0}}
.lamp{transform-box:fill-box;transform-origin:50% 0;animation:sway 4s ease-in-out infinite}
@keyframes sway{0%,100%{transform:rotate(-3deg)}50%{transform:rotate(3deg)}}
.glow{animation:flick 3s ease-in-out infinite}
@keyframes flick{0%,100%{opacity:.8}50%{opacity:1}}
.rays{animation:flick 6s ease-in-out infinite}
.title{animation:fade 1.6s ease-out both}
@keyframes fade{from{opacity:0;transform:translateY(-12px)}to{opacity:1;transform:none}}
.cursor{animation:blink 1s steps(2) infinite}
@keyframes blink{50%{opacity:0}}
.line{transform-box:fill-box;transform-origin:0 50%;animation:type 5s ease-in-out infinite}
@keyframes type{0%{transform:scaleX(0)}60%,100%{transform:scaleX(1)}}
.borrow{transform-box:fill-box;transform-origin:center;animation:borrow 8s ease-in-out infinite}
@keyframes borrow{
0%,10%{transform:translate(0,0) rotate(0)}
25%{transform:translate(0,-14px) rotate(0)}
50%{transform:translate(50px,-30px) rotate(-30deg)}
70%,78%{transform:translate(84px,127px) rotate(-90deg)}
92%,100%{transform:translate(0,0) rotate(0)}}
.read{transform-box:fill-box;transform-origin:50% 100%;animation:nod 3.5s ease-in-out infinite}
@keyframes nod{0%,100%{transform:rotate(0)}50%{transform:rotate(4deg)}}
.page{transform-box:fill-box;transform-origin:0 50%;animation:flip 3.5s ease-in-out infinite}
@keyframes flip{0%,55%{transform:scaleX(1)}75%{transform:scaleX(-1)}100%{transform:scaleX(-1);opacity:0}}
.clock{transform-box:fill-box;transform-origin:50% 100%;animation:tick 12s linear infinite}
@keyframes tick{to{transform:rotate(360deg)}}
.stamp{animation:stamp 8s ease-in-out infinite;opacity:0}
@keyframes stamp{0%,62%{opacity:0;transform:scale(2)}70%,85%{opacity:1;transform:scale(1)}95%,100%{opacity:0}}
</style>
<rect width="900" height="440" fill="url(#wall)"/>
<rect y="355" width="900" height="85" fill="url(#floor)"/>

<line x1="0" y1="355" x2="-30" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="90" y1="355" x2="60" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="180" y1="355" x2="150" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="270" y1="355" x2="240" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="360" y1="355" x2="330" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="450" y1="355" x2="420" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="540" y1="355" x2="510" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="630" y1="355" x2="600" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="720" y1="355" x2="690" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<line x1="810" y1="355" x2="780" y2="440" stroke="#3a2414" stroke-width="1.5" opacity=".5"/>
<g><path d="M395 60 h110 v120 h-110z" fill="#1d2b4a"/><path d="M395 60 a55 55 0 0 1 110 0" fill="#1d2b4a" transform="translate(0,0)"/><path d="M395 60 a55 55 0 0 1 110 0z" fill="#26386a"/><circle cx="470" cy="85" r="14" fill="#fff6c9"/><circle cx="470" cy="85" r="26" fill="url(#glow)"/>
<path d="M395 60 h110 v120 h-110z M450 5 v175 M395 120 h110" fill="none" stroke="#2a1b12" stroke-width="5"/></g>
<polygon class="rays" points="400,180 500,180 560,355 340,355" fill="url(#ray)"/>
<g class="title"><text x="450" y="46" text-anchor="middle" font-family="Georgia,serif" font-size="34" font-weight="bold" fill="#ffe9a8" stroke="#2a1b12" stroke-width=".6">📚 Library Management System</text></g>
<rect x="32" y="87" width="276" height="264" fill="#2e1d12" rx="4"/>
<rect x="40" y="95" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:0.0s"><rect x="44" y="113" width="16" height="40" fill="#8e44ad" rx="1.5"/><rect x="46" y="119" width="12" height="3" fill="#fff" opacity=".45"/><rect x="46" y="125" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:0.22s"><rect x="62" y="115" width="11" height="38" fill="#5d4037" rx="1.5"/><rect x="64" y="121" width="7" height="3" fill="#fff" opacity=".45"/><rect x="64" y="127" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:0.44s"><rect x="75" y="106" width="12" height="47" fill="#455a64" rx="1.5"/><rect x="77" y="112" width="8" height="3" fill="#fff" opacity=".45"/><rect x="77" y="118" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:0.66s"><rect x="89" y="101" width="11" height="52" fill="#27ae60" rx="1.5"/><rect x="91" y="107" width="7" height="3" fill="#fff" opacity=".45"/><rect x="91" y="113" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:0.88s"><rect x="102" y="115" width="11" height="38" fill="#8e44ad" rx="1.5"/><rect x="104" y="121" width="7" height="3" fill="#fff" opacity=".45"/><rect x="104" y="127" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.1s"><rect x="115" y="115" width="17" height="38" fill="#27ae60" rx="1.5"/><rect x="117" y="121" width="13" height="3" fill="#fff" opacity=".45"/><rect x="117" y="127" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.32s"><rect x="134" y="100" width="12" height="53" fill="#8e44ad" rx="1.5"/><rect x="136" y="106" width="8" height="3" fill="#fff" opacity=".45"/><rect x="136" y="112" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.54s"><rect x="148" y="99" width="11" height="54" fill="#d35400" rx="1.5"/><rect x="150" y="105" width="7" height="3" fill="#fff" opacity=".45"/><rect x="150" y="111" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.76s"><rect x="161" y="99" width="14" height="54" fill="#c0392b" rx="1.5"/><rect x="163" y="105" width="10" height="3" fill="#fff" opacity=".45"/><rect x="163" y="111" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.98s"><rect x="177" y="116" width="17" height="37" fill="#27ae60" rx="1.5"/><rect x="179" y="122" width="13" height="3" fill="#fff" opacity=".45"/><rect x="179" y="128" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.2s"><rect x="196" y="100" width="11" height="53" fill="#f39c12" rx="1.5"/><rect x="198" y="106" width="7" height="3" fill="#fff" opacity=".45"/><rect x="198" y="112" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.42s"><rect x="209" y="104" width="15" height="49" fill="#f39c12" rx="1.5"/><rect x="211" y="110" width="11" height="3" fill="#fff" opacity=".45"/><rect x="211" y="116" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.64s"><rect x="226" y="114" width="19" height="39" fill="#455a64" rx="1.5"/><rect x="228" y="120" width="15" height="3" fill="#fff" opacity=".45"/><rect x="228" y="126" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.86s"><rect x="247" y="100" width="15" height="53" fill="#e67e22" rx="1.5"/><rect x="249" y="106" width="11" height="3" fill="#fff" opacity=".45"/><rect x="249" y="112" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.08s"><rect x="264" y="114" width="13" height="39" fill="#455a64" rx="1.5"/><rect x="266" y="120" width="9" height="3" fill="#fff" opacity=".45"/><rect x="266" y="126" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.3s"><rect x="279" y="106" width="14" height="47" fill="#d35400" rx="1.5"/><rect x="281" y="112" width="10" height="3" fill="#fff" opacity=".45"/><rect x="281" y="118" width="10" height="2" fill="#fff" opacity=".3"/></g>
<rect x="32" y="153" width="276" height="6" fill="#4b2f1c"/>
<rect x="40" y="157" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:0.9s"><rect x="44" y="177" width="19" height="38" fill="#455a64" rx="1.5"/><rect x="46" y="183" width="15" height="3" fill="#fff" opacity=".45"/><rect x="46" y="189" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.12s"><rect x="65" y="173" width="11" height="42" fill="#c2185b" rx="1.5"/><rect x="67" y="179" width="7" height="3" fill="#fff" opacity=".45"/><rect x="67" y="185" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.34s"><rect x="78" y="166" width="19" height="49" fill="#2980b9" rx="1.5"/><rect x="80" y="172" width="15" height="3" fill="#fff" opacity=".45"/><rect x="80" y="178" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.56s"><rect x="99" y="161" width="18" height="54" fill="#c2185b" rx="1.5"/><rect x="101" y="167" width="14" height="3" fill="#fff" opacity=".45"/><rect x="101" y="173" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.78s"><rect x="119" y="170" width="16" height="45" fill="#27ae60" rx="1.5"/><rect x="121" y="176" width="12" height="3" fill="#fff" opacity=".45"/><rect x="121" y="182" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.0s"><rect x="137" y="172" width="13" height="43" fill="#d35400" rx="1.5"/><rect x="139" y="178" width="9" height="3" fill="#fff" opacity=".45"/><rect x="139" y="184" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.22s"><rect x="152" y="163" width="15" height="52" fill="#c2185b" rx="1.5"/><rect x="154" y="169" width="11" height="3" fill="#fff" opacity=".45"/><rect x="154" y="175" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.44s"><rect x="169" y="165" width="16" height="50" fill="#16a085" rx="1.5"/><rect x="171" y="171" width="12" height="3" fill="#fff" opacity=".45"/><rect x="171" y="177" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.66s"><rect x="187" y="176" width="12" height="39" fill="#5d4037" rx="1.5"/><rect x="189" y="182" width="8" height="3" fill="#fff" opacity=".45"/><rect x="189" y="188" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.88s"><rect x="201" y="174" width="17" height="41" fill="#2980b9" rx="1.5"/><rect x="203" y="180" width="13" height="3" fill="#fff" opacity=".45"/><rect x="203" y="186" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.1s"><rect x="220" y="164" width="13" height="51" fill="#8e44ad" rx="1.5"/><rect x="222" y="170" width="9" height="3" fill="#fff" opacity=".45"/><rect x="222" y="176" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.32s"><rect x="235" y="177" width="11" height="38" fill="#5d4037" rx="1.5"/><rect x="237" y="183" width="7" height="3" fill="#fff" opacity=".45"/><rect x="237" y="189" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.54s"><rect x="248" y="169" width="16" height="46" fill="#1abc9c" rx="1.5"/><rect x="250" y="175" width="12" height="3" fill="#fff" opacity=".45"/><rect x="250" y="181" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.76s"><rect x="266" y="164" width="16" height="51" fill="#455a64" rx="1.5"/><rect x="268" y="170" width="12" height="3" fill="#fff" opacity=".45"/><rect x="268" y="176" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.98s"><rect x="284" y="177" width="18" height="38" fill="#d35400" rx="1.5"/><rect x="286" y="183" width="14" height="3" fill="#fff" opacity=".45"/><rect x="286" y="189" width="14" height="2" fill="#fff" opacity=".3"/></g>
<rect x="32" y="215" width="276" height="6" fill="#4b2f1c"/>
<rect x="40" y="219" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:1.8s"><rect x="44" y="226" width="15" height="51" fill="#1abc9c" rx="1.5"/><rect x="46" y="232" width="11" height="3" fill="#fff" opacity=".45"/><rect x="46" y="238" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.02s"><rect x="61" y="240" width="12" height="37" fill="#1abc9c" rx="1.5"/><rect x="63" y="246" width="8" height="3" fill="#fff" opacity=".45"/><rect x="63" y="252" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.24s"><rect x="75" y="223" width="15" height="54" fill="#e67e22" rx="1.5"/><rect x="77" y="229" width="11" height="3" fill="#fff" opacity=".45"/><rect x="77" y="235" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.46s"><rect x="92" y="232" width="18" height="45" fill="#1abc9c" rx="1.5"/><rect x="94" y="238" width="14" height="3" fill="#fff" opacity=".45"/><rect x="94" y="244" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.68s"><rect x="112" y="230" width="17" height="47" fill="#c0392b" rx="1.5"/><rect x="114" y="236" width="13" height="3" fill="#fff" opacity=".45"/><rect x="114" y="242" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.9s"><rect x="131" y="230" width="18" height="47" fill="#f39c12" rx="1.5"/><rect x="133" y="236" width="14" height="3" fill="#fff" opacity=".45"/><rect x="133" y="242" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.12s"><rect x="151" y="226" width="12" height="51" fill="#c0392b" rx="1.5"/><rect x="153" y="232" width="8" height="3" fill="#fff" opacity=".45"/><rect x="153" y="238" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.34s"><rect x="165" y="232" width="14" height="45" fill="#f39c12" rx="1.5"/><rect x="167" y="238" width="10" height="3" fill="#fff" opacity=".45"/><rect x="167" y="244" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.56s"><rect x="181" y="229" width="14" height="48" fill="#8e44ad" rx="1.5"/><rect x="183" y="235" width="10" height="3" fill="#fff" opacity=".45"/><rect x="183" y="241" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.78s"><rect x="197" y="239" width="18" height="38" fill="#f39c12" rx="1.5"/><rect x="199" y="245" width="14" height="3" fill="#fff" opacity=".45"/><rect x="199" y="251" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.0s"><rect x="217" y="229" width="18" height="48" fill="#5d4037" rx="1.5"/><rect x="219" y="235" width="14" height="3" fill="#fff" opacity=".45"/><rect x="219" y="241" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.22s"><rect x="237" y="237" width="15" height="40" fill="#8e44ad" rx="1.5"/><rect x="239" y="243" width="11" height="3" fill="#fff" opacity=".45"/><rect x="239" y="249" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.44s"><rect x="254" y="233" width="19" height="44" fill="#1abc9c" rx="1.5"/><rect x="256" y="239" width="15" height="3" fill="#fff" opacity=".45"/><rect x="256" y="245" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.66s"><rect x="275" y="230" width="17" height="47" fill="#e67e22" rx="1.5"/><rect x="277" y="236" width="13" height="3" fill="#fff" opacity=".45"/><rect x="277" y="242" width="13" height="2" fill="#fff" opacity=".3"/></g>
<rect x="32" y="277" width="276" height="6" fill="#4b2f1c"/>
<rect x="40" y="281" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:2.7s"><rect x="44" y="296" width="17" height="43" fill="#f39c12" rx="1.5"/><rect x="46" y="302" width="13" height="3" fill="#fff" opacity=".45"/><rect x="46" y="308" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.92s"><rect x="63" y="298" width="12" height="41" fill="#f39c12" rx="1.5"/><rect x="65" y="304" width="8" height="3" fill="#fff" opacity=".45"/><rect x="65" y="310" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.14s"><rect x="77" y="296" width="14" height="43" fill="#c0392b" rx="1.5"/><rect x="79" y="302" width="10" height="3" fill="#fff" opacity=".45"/><rect x="79" y="308" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.36s"><rect x="93" y="285" width="18" height="54" fill="#f39c12" rx="1.5"/><rect x="95" y="291" width="14" height="3" fill="#fff" opacity=".45"/><rect x="95" y="297" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.58s"><rect x="113" y="294" width="15" height="45" fill="#c0392b" rx="1.5"/><rect x="115" y="300" width="11" height="3" fill="#fff" opacity=".45"/><rect x="115" y="306" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.8s"><rect x="130" y="290" width="13" height="49" fill="#5d4037" rx="1.5"/><rect x="132" y="296" width="9" height="3" fill="#fff" opacity=".45"/><rect x="132" y="302" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.02s"><rect x="145" y="285" width="16" height="54" fill="#2980b9" rx="1.5"/><rect x="147" y="291" width="12" height="3" fill="#fff" opacity=".45"/><rect x="147" y="297" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.24s"><rect x="163" y="287" width="13" height="52" fill="#455a64" rx="1.5"/><rect x="165" y="293" width="9" height="3" fill="#fff" opacity=".45"/><rect x="165" y="299" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.46s"><rect x="178" y="289" width="11" height="50" fill="#e67e22" rx="1.5"/><rect x="180" y="295" width="7" height="3" fill="#fff" opacity=".45"/><rect x="180" y="301" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.68s"><rect x="191" y="291" width="19" height="48" fill="#8e44ad" rx="1.5"/><rect x="193" y="297" width="15" height="3" fill="#fff" opacity=".45"/><rect x="193" y="303" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.9s"><rect x="212" y="291" width="17" height="48" fill="#d35400" rx="1.5"/><rect x="214" y="297" width="13" height="3" fill="#fff" opacity=".45"/><rect x="214" y="303" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.12s"><rect x="231" y="291" width="18" height="48" fill="#c0392b" rx="1.5"/><rect x="233" y="297" width="14" height="3" fill="#fff" opacity=".45"/><rect x="233" y="303" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.34s"><rect x="251" y="301" width="14" height="38" fill="#27ae60" rx="1.5"/><rect x="253" y="307" width="10" height="3" fill="#fff" opacity=".45"/><rect x="253" y="313" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.56s"><rect x="267" y="298" width="18" height="41" fill="#d35400" rx="1.5"/><rect x="269" y="304" width="14" height="3" fill="#fff" opacity=".45"/><rect x="269" y="310" width="14" height="2" fill="#fff" opacity=".3"/></g>
<rect x="32" y="339" width="276" height="6" fill="#4b2f1c"/>
<rect x="592" y="87" width="276" height="264" fill="#2e1d12" rx="4"/>
<rect x="600" y="95" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:0.5s"><rect x="604" y="116" width="16" height="37" fill="#d35400" rx="1.5"/><rect x="606" y="122" width="12" height="3" fill="#fff" opacity=".45"/><rect x="606" y="128" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:0.72s"><rect x="622" y="99" width="11" height="54" fill="#f39c12" rx="1.5"/><rect x="624" y="105" width="7" height="3" fill="#fff" opacity=".45"/><rect x="624" y="111" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:0.94s"><rect x="635" y="114" width="19" height="39" fill="#2980b9" rx="1.5"/><rect x="637" y="120" width="15" height="3" fill="#fff" opacity=".45"/><rect x="637" y="126" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.16s"><rect x="656" y="115" width="11" height="38" fill="#27ae60" rx="1.5"/><rect x="658" y="121" width="7" height="3" fill="#fff" opacity=".45"/><rect x="658" y="127" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.38s"><rect x="669" y="113" width="17" height="40" fill="#e67e22" rx="1.5"/><rect x="671" y="119" width="13" height="3" fill="#fff" opacity=".45"/><rect x="671" y="125" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.6s"><rect x="688" y="106" width="15" height="47" fill="#455a64" rx="1.5"/><rect x="690" y="112" width="11" height="3" fill="#fff" opacity=".45"/><rect x="690" y="118" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.82s"><rect x="705" y="102" width="16" height="51" fill="#d35400" rx="1.5"/><rect x="707" y="108" width="12" height="3" fill="#fff" opacity=".45"/><rect x="707" y="114" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.04s"><rect x="723" y="102" width="12" height="51" fill="#c2185b" rx="1.5"/><rect x="725" y="108" width="8" height="3" fill="#fff" opacity=".45"/><rect x="725" y="114" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.26s"><rect x="737" y="102" width="18" height="51" fill="#16a085" rx="1.5"/><rect x="739" y="108" width="14" height="3" fill="#fff" opacity=".45"/><rect x="739" y="114" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.48s"><rect x="757" y="113" width="12" height="40" fill="#d35400" rx="1.5"/><rect x="759" y="119" width="8" height="3" fill="#fff" opacity=".45"/><rect x="759" y="125" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.7s"><rect x="771" y="109" width="16" height="44" fill="#c2185b" rx="1.5"/><rect x="773" y="115" width="12" height="3" fill="#fff" opacity=".45"/><rect x="773" y="121" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.92s"><rect x="789" y="101" width="13" height="52" fill="#c0392b" rx="1.5"/><rect x="791" y="107" width="9" height="3" fill="#fff" opacity=".45"/><rect x="791" y="113" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.14s"><rect x="804" y="101" width="14" height="52" fill="#2980b9" rx="1.5"/><rect x="806" y="107" width="10" height="3" fill="#fff" opacity=".45"/><rect x="806" y="113" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.36s"><rect x="820" y="100" width="13" height="53" fill="#c0392b" rx="1.5"/><rect x="822" y="106" width="9" height="3" fill="#fff" opacity=".45"/><rect x="822" y="112" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.58s"><rect x="835" y="108" width="19" height="45" fill="#e67e22" rx="1.5"/><rect x="837" y="114" width="15" height="3" fill="#fff" opacity=".45"/><rect x="837" y="120" width="15" height="2" fill="#fff" opacity=".3"/></g>
<rect x="592" y="153" width="276" height="6" fill="#4b2f1c"/>
<rect x="600" y="157" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:1.4s"><rect x="604" y="171" width="12" height="44" fill="#5d4037" rx="1.5"/><rect x="606" y="177" width="8" height="3" fill="#fff" opacity=".45"/><rect x="606" y="183" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.62s"><rect x="618" y="174" width="16" height="41" fill="#2980b9" rx="1.5"/><rect x="620" y="180" width="12" height="3" fill="#fff" opacity=".45"/><rect x="620" y="186" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:1.84s"><rect x="636" y="162" width="14" height="53" fill="#5d4037" rx="1.5"/><rect x="638" y="168" width="10" height="3" fill="#fff" opacity=".45"/><rect x="638" y="174" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.06s"><rect x="652" y="169" width="19" height="46" fill="#e67e22" rx="1.5"/><rect x="654" y="175" width="15" height="3" fill="#fff" opacity=".45"/><rect x="654" y="181" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.28s"><rect x="673" y="173" width="14" height="42" fill="#27ae60" rx="1.5"/><rect x="675" y="179" width="10" height="3" fill="#fff" opacity=".45"/><rect x="675" y="185" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.5s"><rect x="689" y="172" width="17" height="43" fill="#27ae60" rx="1.5"/><rect x="691" y="178" width="13" height="3" fill="#fff" opacity=".45"/><rect x="691" y="184" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.72s"><rect x="708" y="164" width="19" height="51" fill="#2980b9" rx="1.5"/><rect x="710" y="170" width="15" height="3" fill="#fff" opacity=".45"/><rect x="710" y="176" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.94s"><rect x="729" y="179" width="11" height="36" fill="#16a085" rx="1.5"/><rect x="731" y="185" width="7" height="3" fill="#fff" opacity=".45"/><rect x="731" y="191" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.16s"><rect x="742" y="171" width="18" height="44" fill="#27ae60" rx="1.5"/><rect x="744" y="177" width="14" height="3" fill="#fff" opacity=".45"/><rect x="744" y="183" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.38s"><rect x="762" y="165" width="16" height="50" fill="#1abc9c" rx="1.5"/><rect x="764" y="171" width="12" height="3" fill="#fff" opacity=".45"/><rect x="764" y="177" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.6s"><rect x="780" y="168" width="16" height="47" fill="#d35400" rx="1.5"/><rect x="782" y="174" width="12" height="3" fill="#fff" opacity=".45"/><rect x="782" y="180" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.82s"><rect x="798" y="176" width="14" height="39" fill="#27ae60" rx="1.5"/><rect x="800" y="182" width="10" height="3" fill="#fff" opacity=".45"/><rect x="800" y="188" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.04s"><rect x="814" y="173" width="18" height="42" fill="#2980b9" rx="1.5"/><rect x="816" y="179" width="14" height="3" fill="#fff" opacity=".45"/><rect x="816" y="185" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.26s"><rect x="834" y="164" width="14" height="51" fill="#455a64" rx="1.5"/><rect x="836" y="170" width="10" height="3" fill="#fff" opacity=".45"/><rect x="836" y="176" width="10" height="2" fill="#fff" opacity=".3"/></g>
<rect x="592" y="215" width="276" height="6" fill="#4b2f1c"/>
<rect x="600" y="219" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:2.3s"><rect x="604" y="226" width="11" height="51" fill="#e67e22" rx="1.5"/><rect x="606" y="232" width="7" height="3" fill="#fff" opacity=".45"/><rect x="606" y="238" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.52s"><rect x="617" y="239" width="16" height="38" fill="#e67e22" rx="1.5"/><rect x="619" y="245" width="12" height="3" fill="#fff" opacity=".45"/><rect x="619" y="251" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.74s"><rect x="635" y="229" width="12" height="48" fill="#1abc9c" rx="1.5"/><rect x="637" y="235" width="8" height="3" fill="#fff" opacity=".45"/><rect x="637" y="241" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:2.96s"><rect x="649" y="226" width="14" height="51" fill="#f39c12" rx="1.5"/><rect x="651" y="232" width="10" height="3" fill="#fff" opacity=".45"/><rect x="651" y="238" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.18s"><rect x="665" y="231" width="17" height="46" fill="#d35400" rx="1.5"/><rect x="667" y="237" width="13" height="3" fill="#fff" opacity=".45"/><rect x="667" y="243" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.4s"><rect x="684" y="227" width="17" height="50" fill="#8e44ad" rx="1.5"/><rect x="686" y="233" width="13" height="3" fill="#fff" opacity=".45"/><rect x="686" y="239" width="13" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.62s"><rect x="703" y="236" width="12" height="41" fill="#f39c12" rx="1.5"/><rect x="705" y="242" width="8" height="3" fill="#fff" opacity=".45"/><rect x="705" y="248" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.84s"><rect x="717" y="241" width="13" height="36" fill="#f39c12" rx="1.5"/><rect x="719" y="247" width="9" height="3" fill="#fff" opacity=".45"/><rect x="719" y="253" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.06s"><rect x="732" y="237" width="18" height="40" fill="#455a64" rx="1.5"/><rect x="734" y="243" width="14" height="3" fill="#fff" opacity=".45"/><rect x="734" y="249" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.28s"><rect x="752" y="230" width="18" height="47" fill="#f39c12" rx="1.5"/><rect x="754" y="236" width="14" height="3" fill="#fff" opacity=".45"/><rect x="754" y="242" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.5s"><rect x="772" y="224" width="19" height="53" fill="#f39c12" rx="1.5"/><rect x="774" y="230" width="15" height="3" fill="#fff" opacity=".45"/><rect x="774" y="236" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.72s"><rect x="793" y="241" width="11" height="36" fill="#1abc9c" rx="1.5"/><rect x="795" y="247" width="7" height="3" fill="#fff" opacity=".45"/><rect x="795" y="253" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.94s"><rect x="806" y="225" width="12" height="52" fill="#1abc9c" rx="1.5"/><rect x="808" y="231" width="8" height="3" fill="#fff" opacity=".45"/><rect x="808" y="237" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.16s"><rect x="820" y="228" width="13" height="49" fill="#27ae60" rx="1.5"/><rect x="822" y="234" width="9" height="3" fill="#fff" opacity=".45"/><rect x="822" y="240" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.38s"><rect x="835" y="241" width="14" height="36" fill="#16a085" rx="1.5"/><rect x="837" y="247" width="10" height="3" fill="#fff" opacity=".45"/><rect x="837" y="253" width="10" height="2" fill="#fff" opacity=".3"/></g>
<rect x="592" y="277" width="276" height="6" fill="#4b2f1c"/>
<rect x="600" y="281" width="260" height="62" fill="#1f130c"/>
<g class="pop" style="animation-delay:3.2s"><rect x="604" y="294" width="14" height="45" fill="#5d4037" rx="1.5"/><rect x="606" y="300" width="10" height="3" fill="#fff" opacity=".45"/><rect x="606" y="306" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.42s"><rect x="620" y="285" width="14" height="54" fill="#2980b9" rx="1.5"/><rect x="622" y="291" width="10" height="3" fill="#fff" opacity=".45"/><rect x="622" y="297" width="10" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.64s"><rect x="636" y="286" width="15" height="53" fill="#8e44ad" rx="1.5"/><rect x="638" y="292" width="11" height="3" fill="#fff" opacity=".45"/><rect x="638" y="298" width="11" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:3.86s"><rect x="653" y="302" width="13" height="37" fill="#1abc9c" rx="1.5"/><rect x="655" y="308" width="9" height="3" fill="#fff" opacity=".45"/><rect x="655" y="314" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.08s"><rect x="668" y="289" width="16" height="50" fill="#e67e22" rx="1.5"/><rect x="670" y="295" width="12" height="3" fill="#fff" opacity=".45"/><rect x="670" y="301" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.3s"><rect x="686" y="290" width="19" height="49" fill="#5d4037" rx="1.5"/><rect x="688" y="296" width="15" height="3" fill="#fff" opacity=".45"/><rect x="688" y="302" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.52s"><rect x="707" y="286" width="13" height="53" fill="#f39c12" rx="1.5"/><rect x="709" y="292" width="9" height="3" fill="#fff" opacity=".45"/><rect x="709" y="298" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.74s"><rect x="722" y="287" width="19" height="52" fill="#c0392b" rx="1.5"/><rect x="724" y="293" width="15" height="3" fill="#fff" opacity=".45"/><rect x="724" y="299" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:4.96s"><rect x="743" y="298" width="18" height="41" fill="#455a64" rx="1.5"/><rect x="745" y="304" width="14" height="3" fill="#fff" opacity=".45"/><rect x="745" y="310" width="14" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.18s"><rect x="763" y="299" width="11" height="40" fill="#f39c12" rx="1.5"/><rect x="765" y="305" width="7" height="3" fill="#fff" opacity=".45"/><rect x="765" y="311" width="7" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.4s"><rect x="776" y="288" width="13" height="51" fill="#455a64" rx="1.5"/><rect x="778" y="294" width="9" height="3" fill="#fff" opacity=".45"/><rect x="778" y="300" width="9" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.62s"><rect x="791" y="286" width="12" height="53" fill="#c0392b" rx="1.5"/><rect x="793" y="292" width="8" height="3" fill="#fff" opacity=".45"/><rect x="793" y="298" width="8" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:5.84s"><rect x="805" y="287" width="16" height="52" fill="#5d4037" rx="1.5"/><rect x="807" y="293" width="12" height="3" fill="#fff" opacity=".45"/><rect x="807" y="299" width="12" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:6.06s"><rect x="823" y="288" width="19" height="51" fill="#d35400" rx="1.5"/><rect x="825" y="294" width="15" height="3" fill="#fff" opacity=".45"/><rect x="825" y="300" width="15" height="2" fill="#fff" opacity=".3"/></g>
<g class="pop" style="animation-delay:6.28s"><rect x="844" y="302" width="19" height="37" fill="#27ae60" rx="1.5"/><rect x="846" y="308" width="15" height="3" fill="#fff" opacity=".45"/><rect x="846" y="314" width="15" height="2" fill="#fff" opacity=".3"/></g>
<rect x="592" y="339" width="276" height="6" fill="#4b2f1c"/>
<g class="borrow"><rect x="270" y="109" width="16" height="44" fill="#ffd54f" rx="2"/><rect x="273" y="115" width="10" height="3" fill="#7a5a00"/><rect x="273" y="121" width="10" height="2" fill="#7a5a00"/></g>
<g class="lamp"><line x1="450" y1="0" x2="450" y2="215" stroke="#222" stroke-width="2"/><path d="M425 235 q25 -40 50 0z" fill="#2e7d32"/><ellipse cx="450" cy="238" rx="38" ry="38" fill="url(#glow)" class="glow"/><circle cx="450" cy="238" r="5" fill="#fff3b0"/></g>
<g><circle cx="340" cy="85" r="20" fill="#f5e6c8" stroke="#2e1d12" stroke-width="4"/><line x1="340" y1="85" x2="340" y2="72" stroke="#222" stroke-width="2.5"/><line class="clock" x1="340" y1="85" x2="340" y2="70" stroke="#b71c1c" stroke-width="1.5"/></g>
<rect x="330" y="300" width="240" height="14" fill="#8d5a34"/><rect x="340" y="314" width="14" height="45" fill="#6b4226"/><rect x="546" y="314" width="14" height="45" fill="#6b4226"/>
<rect x="395" y="248" width="76" height="50" rx="4" fill="#111"/><rect x="400" y="253" width="66" height="40" fill="#0d2b36"/>
<rect class="line" style="animation-delay:0.0s" x="404" y="258" width="46" height="4" fill="#4dd0e1"/>
<rect class="line" style="animation-delay:0.6s" x="404" y="267" width="36" height="4" fill="#4dd0e1"/>
<rect class="line" style="animation-delay:1.2s" x="404" y="276" width="52" height="4" fill="#4dd0e1"/>
<rect class="cursor" x="404" y="285" width="6" height="4" fill="#fff"/><rect x="428" y="298" width="18" height="6" fill="#333"/>
<g class="stamp" style="transform-box:fill-box;transform-origin:center"><rect x="488" y="262" width="62" height="24" fill="none" stroke="#e53935" stroke-width="2.5" rx="3" transform="rotate(-8 519 274)"/><text x="519" y="279" text-anchor="middle" font-family="Arial" font-weight="bold" font-size="12" fill="#e53935" transform="rotate(-8 519 274)">ISSUED</text></g>
<rect x="340" y="288" width="44" height="10" fill="#2980b9" rx="2"/>
<rect x="341" y="278" width="40" height="10" fill="#c0392b" rx="2"/>
<rect x="342" y="268" width="36" height="10" fill="#27ae60" rx="2"/>
<g><circle cx="433" cy="226" r="0" /></g>
<rect x="130" y="330" width="130" height="10" fill="#8d5a34"/><rect x="140" y="340" width="10" height="20" fill="#6b4226"/><rect x="240" y="340" width="10" height="20" fill="#6b4226"/>
<g class="read"><rect x="170" y="268" width="30" height="46" rx="10" fill="#3949ab"/><circle cx="185" cy="256" r="14" fill="#f1c27d"/><path d="M171 254 q14 -18 28 0 q-14 -6 -28 0z" fill="#3e2723"/><circle cx="180" cy="257" r="1.8" fill="#222"/><circle cx="190" cy="257" r="1.8" fill="#222"/></g>
<rect x="168" y="318" width="34" height="14" fill="#f5f5f5" rx="2"/><rect x="185" y="318" width="1.5" height="14" fill="#999"/><rect class="page" x="185" y="318" width="17" height="14" fill="#e0e0e0"/>
<g class="read" style="animation-duration:4.5s"><rect x="500" y="248" width="28" height="52" rx="10" fill="#c2185b"/><circle cx="514" cy="236" r="13" fill="#e0ac69"/><path d="M501 234 q13 -20 26 0 v14 q-6 -10 -13 -10 t-13 10z" fill="#212121"/><circle cx="509" cy="237" r="1.7" fill="#222"/><circle cx="519" cy="237" r="1.7" fill="#222"/><rect x="505" y="233" width="8" height="6" rx="2" fill="none" stroke="#222" stroke-width="1.2"/><rect x="516" y="233" width="8" height="6" rx="2" fill="none" stroke="#222" stroke-width="1.2"/></g>
<rect x="880" y="320" width="0" height="0"/><rect x="590" y="330" width="26" height="30" fill="#8d4b2f"/><path d="M603 330 q-24 -30 -12 -54 q10 20 12 54 q4 -34 22 -48 q2 28 -22 48z" fill="#2e7d32"/>
<circle class="dust" style="animation-delay:7.0s" cx="378" cy="270" r="1.2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:0.3s" cx="459" cy="315" r="2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:2.9s" cx="558" cy="216" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:4.6s" cx="579" cy="329" r="2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:4.6s" cx="507" cy="270" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:8.5s" cx="536" cy="322" r="2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:8.3s" cx="508" cy="333" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:1.2s" cx="558" cy="251" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:2.8s" cx="361" cy="300" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:0.7s" cx="501" cy="261" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:8.1s" cx="501" cy="277" r="1.2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:2.3s" cx="369" cy="293" r="1.2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:6.7s" cx="365" cy="319" r="1.2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:1.5s" cx="354" cy="301" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:6.4s" cx="500" cy="257" r="1.2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:3.8s" cx="461" cy="303" r="1.6" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:6.5s" cx="421" cy="281" r="1.2" fill="#ffe9a8"/>
<circle class="dust" style="animation-delay:4.1s" cx="334" cy="286" r="2" fill="#ffe9a8"/>
<metadata><c2pa:manifest>AAAWgmp1bWIAAAAeanVtZGMycGEAEQAQgAAAqgA4m3EDYzJwYQAAABZcanVtYgAAAEdqdW1kYzJtYQARABCAAACqADibcQN1cm46YzJwYTo0ZDliNGJhMy0xODBhLTQ2NjAtOGVlNC05NDNjYTdhZDM4YzQAAAADl2p1bWIAAAApanVtZGMyYXMAEQAQgAAAqgA4m3EDYzJwYS5hc3NlcnRpb25zAAAAALxqdW1iAAAARGp1bWRjYm9yABEAEIAAAKoAOJtxE2MycGEuaW5ncmVkaWVudC52MwAAAAAYYzJzaOhuZovUN8vw4rAmGvY/fy0AAABwY2JvcqNpZGM6Zm9ybWF0bWltYWdlL3N2Zyt4bWxqaW5zdGFuY2VJRHgseG1wOmlpZDo0ZWY2MzhkNi00MzA4LTQ2NGQtYTI0Yi01NzA0NWJhN2EyZWRscmVsYXRpb25zaGlwaHBhcmVudE9mAAAB4mp1bWIAAABBanVtZGNib3IAEQAQgAAAqgA4m3ETYzJwYS5hY3Rpb25zLnYyAAAAABhjMnNoNBaYdaEApSTQRCsjfPPflgAAAZljYm9yomdhY3Rpb25zgqJmYWN0aW9ua2MycGEub3BlbmVkanBhcmFtZXRlcnOha2luZ3JlZGllbnRzgaJjdXJseC1zZWxmI2p1bWJmPWMycGEuYXNzZXJ0aW9ucy9jMnBhLmluZ3JlZGllbnQudjNkaGFzaFggMjROQkaFZ7bstMFUzamwaAAXa03Z/L1VeP1RWyitkn2kZmFjdGlvbngdY29tLmFudGhyb3BpYy5jbGF1ZGUucHJvdmlkZWRqcGFyYW1ldGVyc6F4H2NvbS5hbnRocm9waWMub3JpZ2luLWNvbmZpZGVuY2VndW5rbm93bmtkZXNjcmlwdGlvbnhmQ2xhdWRlIHByb3ZpZGVkIHRoaXMgZmlsZSBhdCB0aGUgcmVxdWVzdCBvZiBhIHVzZXIgYW5kIG1heSBoYXZlIGNyZWF0ZWQgb3IgbW9kaWZpZWQgdGhlIGZpbGUgY29udGVudHMubXNvZnR3YXJlQWdlbnShZG5hbWVmQ2xhdWRlcmFsbEFjdGlvbnNJbmNsdWRlZPUAAADIanVtYgAAAEBqdW1kY2JvcgARABCAAACqADibcRNjMnBhLmhhc2guZGF0YQAAAAAYYzJzaC5zn0VhuS7/iy3l5Vs7zfgAAACAY2JvcqVjYWxnZnNoYTI1NmNwYWRMAAAAAAAAAAAAAAAAZGhhc2hYILK2oIRoVg0D0vhuSwwEGY/AlDXpfQ+X9X8Qcds8FtveZG5hbWVuanVtYmYgbWFuaWZlc3RqZXhjbHVzaW9uc4GiZXN0YXJ0GaLEZmxlbmd0aBkeBAAAAj5qdW1iAAAAJ2p1bWRjMmNsABEAEIAAAKoAOJtxA2MycGEuY2xhaW0udjIAAAACD2Nib3KlY2FsZ2ZzaGEyNTZpc2lnbmF0dXJleE1zZWxmI2p1bWJmPS9jMnBhL3VybjpjMnBhOjRkOWI0YmEzLTE4MGEtNDY2MC04ZWU0LTk0M2NhN2FkMzhjNC9jMnBhLnNpZ25hdHVyZWppbnN0YW5jZUlEeCx4bXA6aWlkOjI2MmU0MGIyLWRmMWMtNGY2YS1iODI1LWMyZjRmNzZjYjY2NnJjcmVhdGVkX2Fzc2VydGlvbnODomN1cmx4LXNlbGYjanVtYmY9YzJwYS5hc3NlcnRpb25zL2MycGEuaW5ncmVkaWVudC52M2RoYXNoWCAyNE5CRoVntuy0wVTNqbBoABdrTdn8vVV4/VFbKK2SfaJjdXJseCpzZWxmI2p1bWJmPWMycGEuYXNzZXJ0aW9ucy9jMnBhLmFjdGlvbnMudjJkaGFzaFggktsZhtCF8TNhsDsk1WvnANFKSNwuKVzNlri2uKbRZKSiY3VybHgpc2VsZiNqdW1iZj1jMnBhLmFzc2VydGlvbnMvYzJwYS5oYXNoLmRhdGFkaGFzaFgg6WdCljEvicCivRjyYubyQXcA04OvvFF6Y4bBFQDPihN0Y2xhaW1fZ2VuZXJhdG9yX2luZm+jZG5hbWVvQW50aHJvcGljIEZpbGVzZ3ZlcnNpb25lMS4wLjBrc3BlY1ZlcnNpb25lMi40LjAAABA4anVtYgAAAChqdW1kYzJjcwARABCAAACqADibcQNjMnBhLnNpZ25hdHVyZQAAABAIY2JvctKEWQISogEmGCFZAgowggIGMIIBjaADAgECAhRA5aAK7sI50L64g/oGQgU9Z1UTADAKBggqhkjOPQQDAzBJMRcwFQYDVQQKEw5BbnRocm9waWMsIFBCQzEuMCwGA1UEAxMlQW50aHJvcGljIENvbnRlbnQgQ3JlZGVudGlhbHMgUm9vdCBDQTAeFw0yNjA4MDcxODQzNTZaFw0yODA4MDYxOTQzNTZaMEQxFzAVBgNVBAoTDkFudGhyb3BpYywgUEJDMSkwJwYDVQQDEyBBbnRocm9waWMgQ2xhdWRlIENvbnRlbnQgU2lnbmluZzBZMBMGByqGSM49AgEGCCqGSM49AwEHA0IABJh6CmvLUBgFFNU0vUKlOVtE6djd17L5SuwX0LemFisBM3dkd/3cyjxFA3Qo5S46fX0/ihY0VZ7mfb9KF703t5OjWDBWMA4GA1UdDwEB/wQEAwIHgDAVBgNVHSUEDjAMBgorBgEEAYPoXgIBMAwGA1UdEwEB/wQCMAAwHwYDVR0jBBgwFoAUzlHiBIFOZFsj+OPEz5o+nMHXXMIwCgYIKoZIzj0EAwMDZwAwZAIwMXMdFJ4BetLLVY7ORuE9noqbbAZOZn/aArXyTwFAZfKrPzxF2vPoJNf1+UCdg1XGAjBwX1zd9WGqYkqmL5SFqw1QySjr1zJfpJM9+1rdDwSPLMOPOjKuiXjoU/pUUeG9RwmhY3BhZFkNngAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAPZYQKLIKn9RO94y5HZXLg5CE4vHdYABGcJdJ68XZvgnWFRR7PVJN8r29UIiXEoFfbZCvTP/q1gZ3LFw/cfwuJfnA6M=</c2pa:manifest></metadata></svg>
# 🚀 Enterprise Library Management System

**A full-stack digital library built with Spring Boot, React and OAuth2 — with fines, subscriptions, waiting queues and real payments.**

![Java](https://img.shields.io/badge/Java-17+-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-Vite-61DAFB?logo=react&logoColor=black)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql&logoColor=white)
![Razorpay](https://img.shields.io/badge/Payments-Razorpay-0C2451?logo=razorpay&logoColor=white)
![License](https://img.shields.io/badge/license-MIT-blue)

</div>

---

## 📖 About

Most student projects stop at CRUD. This one simulates a real digital library: automatic fine calculation, reservation queues, recurring membership plans and real-money payments, all behind role-based security.

## ✨ Features

### 🔐 Authentication & Security
- **Google OAuth2** one-click login
- **JWT** stateless session management
- **RBAC** with separate **Admin** and **User** panels
- **Protected routes** on the frontend (React Private Routes)

### 📚 Book & Inventory Management
- **Bulk book upload** (batch processing)
- **Copy tracking**: total copies vs available copies
- **Soft delete** so books are marked inactive, never lost
- **ISBN validation** to prevent duplicate entries

### 💳 Payments & Finance (Razorpay)
- **Fine payments**: late returns are fined per day, and borrowing is blocked until the fine is paid
- **Membership plans** (Gold / Silver) with expiry and auto-renewal logic
- **Transaction history** with success, failure and retry handling
- **Webhooks and payment verification**

### ⏳ Reservations & Queue
- **Waiting list** with live position (#1, #2 …)
- **Auto-notification** to the next user when a book is returned
- **Concurrency handling** so two users can't grab the last copy at once

### 🔄 Lending Lifecycle
- **Checkout validation**: active plan, no overdue fines, borrow limit not reached
- **Scheduler** that auto-marks overdue books
- **Renewals** only when nobody is waiting

### 📊 Analytics Dashboard
- Monthly **revenue** charts
- **User growth** tracking
- **Book popularity** by genre

## 🛠️ Tech Stack

### Backend
| Technology | Purpose |
|---|---|
| ![Java](https://img.shields.io/badge/Java%2017+-ED8B00?logo=openjdk&logoColor=white) | Core language |
| ![Spring Boot](https://img.shields.io/badge/Spring%20Boot%203-6DB33F?logo=springboot&logoColor=white) | Application framework |
| ![Spring Security](https://img.shields.io/badge/Spring%20Security%206-6DB33F?logo=springsecurity&logoColor=white) | Authentication & authorization |
| ![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white) | Stateless tokens |
| ![OAuth2](https://img.shields.io/badge/OAuth2-Google%20Login-4285F4?logo=google&logoColor=white) | Social login |
| ![Hibernate](https://img.shields.io/badge/Hibernate%20/%20JPA-59666C?logo=hibernate&logoColor=white) | ORM |
| ![MySQL](https://img.shields.io/badge/MySQL%208-4479A1?logo=mysql&logoColor=white) | Database |
| ![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white) | Build tool (plus Lombok) |

### Frontend
| Technology | Purpose |
|---|---|
| ![React](https://img.shields.io/badge/React-61DAFB?logo=react&logoColor=black) ![Vite](https://img.shields.io/badge/Vite-646CFF?logo=vite&logoColor=white) | UI framework and build tool |
| ![Redux](https://img.shields.io/badge/Redux%20Toolkit-764ABC?logo=redux&logoColor=white) | State management |
| ![React Router](https://img.shields.io/badge/React%20Router-CA4245?logo=reactrouter&logoColor=white) | Routing and private routes |
| ![Axios](https://img.shields.io/badge/Axios-5A29E4?logo=axios&logoColor=white) | HTTP client with token interceptors |
| ![Tailwind](https://img.shields.io/badge/Tailwind%20CSS-06B6D4?logo=tailwindcss&logoColor=white) ![MUI](https://img.shields.io/badge/Material%20UI-007FFF?logo=mui&logoColor=white) | Styling and components |
| ![Chart.js](https://img.shields.io/badge/Recharts%20/%20Chart.js-FF6384?logo=chartdotjs&logoColor=white) | Dashboard charts |

### Payments & Tools
![Razorpay](https://img.shields.io/badge/Razorpay-0C2451?logo=razorpay&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?logo=postman&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)

## 🚀 Getting Started

### Prerequisites
Java 17+, Maven, Node.js 18+, MySQL 8, a Google OAuth2 client ID, and Razorpay test keys.

### Backend
```bash
cd backend
# configure src/main/resources/application.properties
#   spring.datasource.url / username / password
#   spring.security.oauth2.client.registration.google.client-id / client-secret
#   jwt.secret
#   razorpay.key-id / razorpay.key-secret
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## 📂 Project Structure
```
├── backend/     # Spring Boot (controllers, services, repositories, security)
├── frontend/    # React + Vite (pages, redux store, components)
├── library-animation.svg
└── README.md
```

## 🎥 Reference
Built while following this [YouTube playlist](https://www.youtube.com/playlist?list=PL7Oro2kvkIzIpLa5KwcGaCLQvQY1YxNe5).

## 📜 License
MIT
