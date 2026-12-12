import React from 'react';

/**
 /**
 * A rectangle with rounded borders.
 * 
 * By Claude
 *
 * Usage:
 *   <TagComponent width={240} height={120} radius={24}
 *     fill="#3f51b5" borderColor="#1a237e" borderWidth={2}>
 *     Contenu optionnel
 *   </TagComponent>
 */
export interface TagComponentProps {
    tagClass?: string;
  width?: number;
  height?: number;
  radius?: number;
  fill?: string;
  borderColor?: string;
  borderWidth?: number;
  children?: React.ReactNode;
}

export function TagComponent({
  tagClass = "",
  width = 10,
  height = 10,
  radius = 5,
  borderColor = '#1a237e',
  fill = undefined,
  borderWidth = 1,
  children,
}: TagComponentProps) {
  return (
    <div
      className={tagClass}
      style={{
        width,
        height,
        borderRadius: radius,
        backgroundColor: fill,
        color: '#fff',
        border: `${borderWidth}px solid ${borderColor}`,
        boxSizing: 'border-box',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        fontFamily: 'sans-serif',
      }}
    >
      {children}
    </div>
  );
}

export default TagComponent;