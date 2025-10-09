'use client'

import Link from "next/link";
import { usePathname } from "next/navigation";
import { useState, useEffect } from "react";

function Navbar() {
  const [scrolled, setScrolled] = useState(false);
  const [isOpen, setIsOpen] = useState(false);
  const pathname = usePathname();

  const handleSmoothScroll = (e: React.MouseEvent<HTMLAnchorElement>, id: string) => {
      const onHomePage = pathname === "/";
      if (onHomePage) {
          e.preventDefault();
          const target = document.getElementById(id);
          if (target) {
              target.scrollIntoView({ behavior: 'smooth', block: 'start' });
          }
      }
      setIsOpen(false);
  };

  useEffect(() => {
        const handleScroll = () => {
            const scrollTop = window.scrollY;
            if (scrollTop > 80) {
                setScrolled(true);
            } else {
                setScrolled(false);
            }
        };

        window.addEventListener("scroll", handleScroll);

        return () => window.removeEventListener("scroll", handleScroll);
    }, []);

  return (
    <nav className={`
      flex flex-row justify-between items-center 
      w-full fixed top-0 z-50 h-16 px-8 sm:px-24 py-5 
      transition-colors duration-500 ease-in-out
      ${scrolled ? "bg-[#fcfaf4]" : "bg-transparent"}
    `}>
      <button className="bg-transparent border-none text-[#1F2A37] text-[18px] font-bold">
        AI Meal Planner
      </button>
      <ul className="flex flex-row list-none gap-4">
        <li className="inline-block mx-4 cursor-pointer text-[#1F2A37] text-[18px]">
          <Link href="/#home" onClick={(e) => handleSmoothScroll(e, "home")}>Home</Link>
        </li>
        <li className="inline-block mx-4 cursor-pointer text-[#1F2A37] text-[18px]">
          <Link href="/#about" onClick={(e) => handleSmoothScroll(e, "about")}>About</Link>
        </li>
        <li className="inline-block mx-4 cursor-pointer text-[#1F2A37] text-[18px]">
          <Link href="/#planner" onClick={(e) => handleSmoothScroll(e, "planner")}>Planner</Link>
        </li>
        <li className="inline-block mx-4 cursor-pointer text-[#1F2A37] text-[18px]">
          <Link href="/#profile" onClick={(e) => handleSmoothScroll(e, "profile")}>Profile</Link>
        </li>
      </ul>
    </nav>
  )
}

export default Navbar
