import React, { useEffect, useRef } from 'react'
import anime from 'animejs'

// Pass `children` instead of `value` to put a control (e.g. a dropdown) where the big number goes.
const StatCard = ({ title, value, subtitle, icon, delay = 0, children }) => {
  const cardRef = useRef(null)
  const valueRef = useRef(null)

  // Animate card entrance once, when the card first appears
  useEffect(() => {
    anime({
      targets: cardRef.current,
      translateY: [20, 0],
      opacity: [0, 1],
      duration: 800,
      delay: delay,
      easing: 'easeOutCubic'
    })
  }, [delay])

  // Animate value counter, again whenever the number changes
  useEffect(() => {
    if (typeof value === 'number' && valueRef.current) {
      anime.remove(valueRef.current)
      anime({
        targets: valueRef.current,
        innerHTML: [0, value],
        easing: 'easeOutExpo',
        duration: 1500,
        delay: delay + 200,
        round: 1
      })
    }
  }, [value, delay])

  return (
    <div ref={cardRef} className="stat-card opacity-0">
      <div className="flex items-start justify-between">
        <div className="flex-1">
          <p className="text-f1-lightGray text-sm font-medium mb-2">{title}</p>
          {children ? (
            <div className="mb-1">{children}</div>
          ) : (
            <p ref={valueRef} className="text-3xl font-bold text-f1-white mb-1">
              {typeof value === 'number' ? 0 : value}
            </p>
          )}
          {subtitle && (
            <p className="text-f1-lightGray text-xs">{subtitle}</p>
          )}
        </div>
        {icon && (
          <div className="text-f1-red text-2xl ml-4">
            {icon}
          </div>
        )}
      </div>
    </div>
  )
}

export default StatCard
