import React, { useId } from 'react'

/**
 * Season picker.
 *
 * A native <select> on purpose: it works with the keyboard, screen readers
 * and the phone's own picker without extra code, and there are only a
 * handful of seasons to choose from.
 *
 * size="lg" sits in a stat card where the big number would be.
 * size="sm" is the compact version shown on narrow screens.
 */
const SeasonSelect = ({ seasons, value, onChange, size = 'lg', label = 'Season' }) => {
  const id = useId()
  const sizeClasses = size === 'lg'
    ? 'text-3xl pl-3 pr-11 py-0.5'
    : 'text-xl pl-3 pr-10 py-1.5'

  return (
    <div className="relative inline-block">
      <label htmlFor={id} className="sr-only">{label}</label>
      <select
        id={id}
        value={value}
        onChange={(event) => onChange(Number(event.target.value))}
        style={{ colorScheme: 'dark' }}
        className={`appearance-none bg-f1-black/40 border border-f1-gray hover:border-f1-red focus:border-f1-red focus:outline-none focus-visible:ring-2 focus-visible:ring-f1-red/60 rounded-lg text-f1-white font-bold cursor-pointer transition-colors ${sizeClasses}`}
      >
        {seasons.map((season) => (
          <option key={season} value={season} className="bg-f1-darkGray text-f1-white">
            {season}
          </option>
        ))}
      </select>
      <svg
        className="pointer-events-none absolute right-3 top-1/2 -translate-y-1/2 w-5 h-5 text-f1-red"
        fill="none"
        stroke="currentColor"
        viewBox="0 0 24 24"
        aria-hidden="true"
      >
        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M19 9l-7 7-7-7" />
      </svg>
    </div>
  )
}

export default SeasonSelect
