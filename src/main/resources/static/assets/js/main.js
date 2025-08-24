/*====== MENU =====*/
const showMenu = (toggleId,navId) =>{
    const toggle = document.getElementById(toggleId),
        nav = document.getElementById(navId)

    if(toggle && nav){
        toggle.addEventListener('click', ()=>{
            nav.classList.toggle('show')
        })
    }
}
showMenu('nav-toggle','nav-menu')

/*====== RELLAX =====*/
var rellax = new Rellax('.parallax');


/*====== ANIMATE GSAP ======*/
/*Navbar*/
// gsap.from('.nav__logo', {opacity:0, duration: 3, delay: .5, y: 30, ease:'expo.out'});
// gsap.from('.nav__toggle', {opacity:0, duration: 3, delay: .7, y: 30, ease:'expo.out'});
// gsap.from('.nav__item', {opacity: 0, duration: 3, delay: .7, y: 35, ease:'expo.out', stagger: .2})

/*Text*/
gsap.to('.home__title', {
    opacity:1,
    duration: 2,
    delay: 0.3,
    y: 0,
    // ease:'expo.out',
    ease:'none',
    onComplete: function() {
        // Ensure text stays visible on mobile devices
        document.querySelector('.home__title').style.opacity = '1';
        document.querySelector('.home__title').style.visibility = 'visible';
    }
});
gsap.to('.home__subtitle', {
    opacity:1,
    duration: 2,
    delay: 0.5,
    y: 0,
    // ease:'expo.out',
    ease:'none',
    onComplete: function() {
        // Ensure text stays visible on mobile devices
        document.querySelector('.home__subtitle').style.opacity = '1';
        document.querySelector('.home__subtitle').style.visibility = 'visible';
    }
});

/*Scroll*/
gsap.from('.home__scroll', {opacity:0, duration: 3, delay: 1.5, y: 25, ease:'expo.out'});


/*====== SCROLL REVEAL SECTION ======*/
const sr = ScrollReveal({
    duration: 2500,
    reset: true
});

/*Data*/
sr.reveal('.section__data',{origin: 'left',distance: '70px'});

/*Imgs*/
sr.reveal('.section__img',{origin: 'left',distance: '90px',delay: 200});
