package com.roombooking.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FrontendController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String index() {
        String html = """
                <!doctype html>
                <html>
                <head>
                <meta charset="utf-8">
                <meta name="viewport" content="width=device-width,initial-scale=1">
                <title>Room Booking App</title>
                <style>
                body{font-family:Segoe UI,Arial,Helvetica,sans-serif;margin:0;padding:0;background:#f7f7f7}
                header{background:#2b6cb0;color:#fff;padding:12px 20px;display:flex;align-items:center;justify-content:space-between}
                nav button{margin-left:8px;padding:6px 10px;border-radius:4px;border:none;background:#fff;color:#2b6cb0;cursor:pointer}
                main{padding:20px}
                .room{background:#fff;border:1px solid #e2e8f0;padding:12px;margin-bottom:10px;border-radius:6px}
                .actions button{margin-right:6px}
                .form{background:#fff;padding:16px;border-radius:6px;border:1px solid #e2e8f0;max-width:420px}
                </style>
                </head>
                <body>
                <header>
                  <h1>Room Booking</h1>
                  <nav>
                    <button id="nav-rooms">Rooms</button>
                    <button id="nav-login">Login</button>
                    <button id="nav-register">Register</button>
                    <button id="nav-bookings">My Bookings</button>
                    <button id="nav-logout" style="display:none">Logout</button>
                  </nav>
                </header>
                <main id="app">
                  <section id="rooms-page" class="page"></section>
                  <section id="login-page" class="page" style="display:none"></section>
                  <section id="register-page" class="page" style="display:none"></section>
                  <section id="bookings-page" class="page" style="display:none"></section>
                </main>

                <template id="room-tpl">
                  <div class="room">
                    <h3 class="name"></h3>
                    <div class="meta"></div>
                    <p class="desc"></p>
                    <div class="actions"></div>
                  </div>
                </template>

                <script>
                const api = {
                  rooms: '/api/rooms',
                  register: '/api/users/register',
                  login: '/api/users/login',
                  bookings: '/api/bookings'
                };

                function $(id){return document.getElementById(id)}

                function setUser(user){
                  if(user){
                    localStorage.setItem('rbs_user', JSON.stringify(user));
                    $('nav-logout').style.display = 'inline-block';
                    $('nav-login').style.display = 'none';
                    $('nav-register').style.display = 'none';
                  } else {
                    localStorage.removeItem('rbs_user');
                    $('nav-logout').style.display = 'none';
                    $('nav-login').style.display = 'inline-block';
                    $('nav-register').style.display = 'inline-block';
                  }
                }

                function getUser(){
                  const s = localStorage.getItem('rbs_user');
                  return s ? JSON.parse(s) : null;
                }

                async function loadRooms(){
                  const res = await fetch(api.rooms);
                  const json = await res.json();
                  const rooms = json.data || json;
                  renderRooms(rooms);
                }

                function renderRooms(rooms){
                  const container = $('rooms-page');
                  container.innerHTML = '';
                  if(!rooms || rooms.length===0){container.innerText='No rooms found.';return}
                  rooms.forEach(r=>{
                    const tpl = document.getElementById('room-tpl');
                    const node = tpl.content.cloneNode(true);
                    node.querySelector('.name').innerText = r.hotelName + ' - ' + r.roomType + ' ('+r.roomNumber+')';
                    node.querySelector('.meta').innerText = 'Price: ' + (r.pricePerNight || r.price) ;
                    node.querySelector('.desc').innerText = r.description || '';
                    const actions = node.querySelector('.actions');
                    if(r.available === false || r.isAvailable === false){
                      actions.innerHTML = '<em>Unavailable</em>';
                    } else {
                      const btn = document.createElement('button');
                      btn.innerText = 'Book';
                      btn.onclick = ()=>openBookingForm(r.id);
                      actions.appendChild(btn);
                    }
                    container.appendChild(node);
                  });
                }

                function showPage(page){
                  document.querySelectorAll('.page').forEach(p=>p.style.display='none');
                  $('nav-logout').style.display = getUser() ? 'inline-block':'none';
                  if(page==='rooms') { $('rooms-page').style.display='block'; loadRooms(); }
                  if(page==='login') { $('login-page').style.display='block'; renderLogin(); }
                  if(page==='register') { $('register-page').style.display='block'; renderRegister(); }
                  if(page==='bookings') { $('bookings-page').style.display='block'; renderBookings(); }
                }

                function renderLogin(){
                  const el = $('login-page');
                  el.innerHTML = `<div class="form">\n<h2>Login</h2>\n<label>Email</label><input id="login-email" type="email"><br>\n<label>Password</label><input id="login-password" type="password"><br>\n<button id="do-login">Login</button>\n<div id="login-msg"></div>\n</div>`;
                  $('do-login').onclick = async ()=>{
                    const email = $('login-email').value.trim();
                    const password = $('login-password').value.trim();
                    try{
                      const res = await fetch(api.login,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({email,password})});
                      const j = await res.json();
                      if(!res.ok) { $('login-msg').innerText = j.message || JSON.stringify(j); return }
                      const user = j.data || j;
                      setUser(user);
                      alert('Login successful');
                      showPage('rooms');
                    }catch(e){$('login-msg').innerText = e.message}
                  };
                }

                function renderRegister(){
                  const el = $('register-page');
                  el.innerHTML = `<div class="form">\n<h2>Register</h2>\n<label>Full name</label><input id="reg-name"><br>\n<label>Email</label><input id="reg-email" type="email"><br>\n<label>Phone</label><input id="reg-phone"><br>\n<label>Password</label><input id="reg-password" type="password"><br>\n<button id="do-register">Register</button>\n<div id="reg-msg"></div>\n</div>`;
                  $('do-register').onclick = async ()=>{
                    const fullName = $('reg-name').value.trim();
                    const email = $('reg-email').value.trim();
                    const phoneNumber = $('reg-phone').value.trim();
                    const password = $('reg-password').value.trim();
                    try{
                      const res = await fetch(api.register,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({fullName,email,phoneNumber,password})});
                      const j = await res.json();
                      if(!res.ok){$('reg-msg').innerText = j.message || JSON.stringify(j); return}
                      const user = j.data || j;
                      setUser(user);
                      alert('Registered and logged in');
                      showPage('rooms');
                    }catch(e){$('reg-msg').innerText=e.message}
                  };
                }

                async function openBookingForm(roomId){
                  const user = getUser();
                  if(!user){ alert('Please login or register before booking'); showPage('login'); return }
                  const checkIn = prompt('Enter check-in date (YYYY-MM-DD)');
                  if(!checkIn) return;
                  const checkOut = prompt('Enter check-out date (YYYY-MM-DD)');
                  if(!checkOut) return;
                  try{
                    const body = {userId: user.id, roomId: roomId, checkInDate: checkIn, checkOutDate: checkOut};
                    const res = await fetch(api.bookings,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body)});
                    const j = await res.json();
                    if(!res.ok){ alert('Booking failed: '+(j.message||JSON.stringify(j))); return }
                    alert('Booking confirmed!');
                    showPage('bookings');
                  }catch(e){alert('Error: '+e.message)}
                }

                async function renderBookings(){
                  const el = $('bookings-page');
                  const user = getUser();
                  if(!user){ el.innerHTML='<p>Please login to see your bookings.</p>'; return }
                  try{
                    const res = await fetch(api.bookings + '/user/' + user.id);
                    const j = await res.json();
                    if(!res.ok){ el.innerText = j.message || JSON.stringify(j); return }
                    const list = j.data || j;
                    if(!Array.isArray(list) || list.length===0){ el.innerHTML='<p>No bookings yet.</p>'; return }
                    el.innerHTML = '';
                    list.forEach(b=>{
                      const div = document.createElement('div'); div.className='room';
                      div.innerHTML = `<strong>${b.hotelName} - ${b.roomType} (${b.roomNumber})</strong><div>Check-in: ${b.checkInDate} Check-out: ${b.checkOutDate}</div><div>Status: ${b.bookingStatus}</div>`;
                      const btn = document.createElement('button'); btn.innerText='Cancel Booking'; btn.onclick=async()=>{
                        if(!confirm('Cancel booking?')) return;
                        const r = await fetch(api.bookings + '/' + b.id,{method:'DELETE'});
                        const jr = await r.json();
                        if(!r.ok){ alert('Cancel failed: '+(jr.message||JSON.stringify(jr))); return }
                        alert('Cancelled'); renderBookings();
                      };
                      div.appendChild(btn);
                      el.appendChild(div);
                    });
                  }catch(e){el.innerText = e.message}
                }

                document.addEventListener('DOMContentLoaded', ()=>{
                  $('nav-rooms').onclick = ()=>showPage('rooms');
                  $('nav-login').onclick = ()=>showPage('login');
                  $('nav-register').onclick = ()=>showPage('register');
                  $('nav-bookings').onclick = ()=>showPage('bookings');
                  $('nav-logout').onclick = ()=>{ setUser(null); alert('Logged out'); showPage('rooms') };
                  setUser(getUser());
                  showPage('rooms');
                });
                </script>
                </body>
                </html>
                """;
        return html;
    }
}
